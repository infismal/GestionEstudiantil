package UserInterface;

import BusinessLogic.*;
import DataAccess.*;
import Criteria.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainFrame extends JFrame {

	private StudentList list;
	private GradesTree tree;
	private StudentDAO studentDAO;
	private GradesDAO gradesDAO;
	private Reports reports;
	private Averages averages;

	public MainFrame() {
		list = new StudentList();
		tree = new GradesTree();
		studentDAO = new StudentDAO();
		gradesDAO = new GradesDAO();
		reports = new Reports();
		averages = new Averages();

		setTitle("Sistema de Gestión Estudiantil");
		setSize(500, 600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		try {
			loadData();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}

		JPanel panelBotones = new JPanel();
		panelBotones.setLayout(new GridLayout(12, 1, 10, 10));
		panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		String[] opciones = {
			"Registrar estudiante",
			"Mostrar estudiantes",
			"Buscar estudiante",
			"Eliminar estudiante",
			"Registrar/Modificar nota",
			"Consultar notas",
			"Calcular promedio",
			"Ordenar estudiantes",
			"Comparación de búsquedas",
			"Mostrar árbol",
			"Reportes"
		};

		for (int i = 0; i < opciones.length; i++) {
			int index = i + 1;
			JButton btn = new JButton(opciones[i]);
			btn.addActionListener(e -> ejecutarOpcion(index));
			panelBotones.add(btn);
		}

		add(panelBotones, BorderLayout.CENTER);
	}

	private void loadData() throws Exception {
		list = new StudentList();
		tree = new GradesTree();
		List<StudentDTO> students = studentDAO.readAll();
		List<GradesDTO> gradesList = gradesDAO.readAll();
		for (int i = 0; i < students.size(); i++) {
			StudentClass sc = new StudentClass(students.get(i), gradesList.get(i));
			list.insert(sc);
			tree.insertNodeFromDB(sc);
		}
	}

	// Seleccionar estudiante de una lista visual
	private StudentNode seleccionarEstudiante() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes registrados");
			return null;
		}

		StudentNode[] array = list.toArray();
		String[] items = new String[array.length];
		for (int i = 0; i < array.length; i++) {
			items[i] = array[i].getIdStudent() + " - " + array[i].getName() + " " + array[i].getLastName();
		}

		JList<String> jlist = new JList<>(items);
		jlist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		jlist.setFont(new Font("Monospaced", Font.PLAIN, 14));
		JScrollPane scrollPane = new JScrollPane(jlist);
		scrollPane.setPreferredSize(new Dimension(400, 300));

		int result = JOptionPane.showConfirmDialog(this, scrollPane, "Seleccione estudiante", JOptionPane.OK_CANCEL_OPTION);
		if (result == JOptionPane.OK_OPTION && jlist.getSelectedIndex() >= 0) {
			return array[jlist.getSelectedIndex()];
		}
		return null;
	}

	// Obtener facultades únicas
	private String[] getFacultades() {
		Set<String> facultades = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			facultades.add(aux.getFaculty());
			aux = aux.getNext();
		}
		return facultades.toArray(new String[0]);
	}

	// Obtener carreras únicas
	private String[] getCarreras() {
		Set<String> carreras = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			carreras.add(aux.getCareer());
			aux = aux.getNext();
		}
		return carreras.toArray(new String[0]);
	}

	// Seleccionar facultad de lista
	private String seleccionarFacultad() throws Exception {
		String[] facultades = getFacultades();
		if (facultades.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay facultades registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione facultad:",
			"Facultad", JOptionPane.QUESTION_MESSAGE, null, facultades, facultades[0]);
		return selected;
	}

	// Seleccionar carrera de lista
	private String seleccionarCarrera() throws Exception {
		String[] carreras = getCarreras();
		if (carreras.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay carreras registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione carrera:",
			"Carrera", JOptionPane.QUESTION_MESSAGE, null, carreras, carreras[0]);
		return selected;
	}

	// Obtener facultades y carreras de la EPN
	private Map<String, String[]> getFacultadesCarrerasEPN() {
		Map<String, String[]> mapa = new HashMap<>();
		mapa.put("Ciencias", new String[]{"Economía", "Física", "Matemática", "Matemática Aplicada"});
		mapa.put("Ciencias Administrativas", new String[]{"Administración de Empresas", "Ingeniería de la Producción"});
		mapa.put("Geología y Petróleos", new String[]{"Geología", "Petróleos"});
		mapa.put("Ingeniería Civil y Ambiental", new String[]{"Ingeniería Ambiental", "Ingeniería Civil"});
		mapa.put("Ingeniería Eléctrica y Electrónica", new String[]{"Electricidad", "Electrónica y Automatización", "Tecnologías de la Información", "Telecomunicaciones"});
		mapa.put("Ingeniería Mecánica", new String[]{"Materiales", "Mecánica", "Mecatrónica"});
		mapa.put("Ingeniería Química y Agroindustria", new String[]{"Agroindustria", "Ingeniería Química"});
		mapa.put("Ingeniería de Sistemas", new String[]{"Computación", "Ciencia de Datos e Inteligencia Artificial", "Software", "Sistemas de Información"});
		return mapa;
	}

	// Pedir entero de forma segura
	private int pedirEntero(String mensaje) throws Exception {
		String input = JOptionPane.showInputDialog(mensaje);
		if (input == null || input.trim().isEmpty()) {
			throw new Exception("El campo no puede estar vacío");
		}
		try {
			return Integer.parseInt(input.trim());
		} catch (NumberFormatException e) {
			throw new Exception("Debe ingresar un número entero válido");
		}
	}

	private void ejecutarOpcion(int opcion) {
		try {
			switch (opcion) {
				case 1 -> registrarEstudiante();
				case 2 -> mostrarEstudiantes();
				case 3 -> buscarEstudiante();
				case 4 -> eliminarEstudiante();
				case 5 -> modificarNota();
				case 6 -> consultarNotas();
				case 7 -> calcularPromedio();
				case 8 -> ordenarEstudiantes();
				case 9 -> compararBusquedas();
				case 10 -> mostrarArbol();
				case 11 -> mostrarReportes();
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
		}
	}

	private void registrarEstudiante() throws Exception {
		JTextField idField = new JTextField();
		JTextField nameField = new JTextField();
		JTextField lastNameField = new JTextField();
		JTextField idCardField = new JTextField();

		Map<String, String[]> facultadesCarreras = getFacultadesCarrerasEPN();
		String[] facultades = facultadesCarreras.keySet().toArray(new String[0]);

		JComboBox<String> facultadCombo = new JComboBox<>(facultades);
		JComboBox<String> carreraCombo = new JComboBox<>(facultadesCarreras.get(facultades[0]));

		facultadCombo.addActionListener(e -> {
			String facultadSeleccionada = (String) facultadCombo.getSelectedItem();
			String[] carreras = facultadesCarreras.get(facultadSeleccionada);
			carreraCombo.removeAllItems();
			for (String c : carreras) {
				carreraCombo.addItem(c);
			}
		});

		Object[] message = {
			"ID del estudiante:", idField,
			"Nombre:", nameField,
			"Apellido:", lastNameField,
			"Cédula:", idCardField,
			"Facultad:", facultadCombo,
			"Carrera:", carreraCombo
		};

		int option = JOptionPane.showConfirmDialog(null, message, "Registrar Estudiante", JOptionPane.OK_CANCEL_OPTION);
		if (option == JOptionPane.OK_OPTION) {
			int id = Integer.parseInt(idField.getText());
			int idCard = Integer.parseInt(idCardField.getText());

			String career = carreraCombo.getSelectedItem().toString();
			String faculty = facultadCombo.getSelectedItem().toString();

			StudentDTO sDto = new StudentDTO(id, nameField.getText(), lastNameField.getText(), idCard, career, faculty);
			GradesDTO gDto = new GradesDTO();
			gDto.setIdStudent(id);
			gDto.setGradesOfMath(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfPhysic(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfAlgebra(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfQuimic(new Float[]{0f, 0f, 0f, 0f, 0f});

			StudentClass sc = new StudentClass(sDto, gDto);
			sc.createStudent(list, tree);
			loadData();
			JOptionPane.showMessageDialog(this, "Estudiante registrado exitosamente.");
		}
	}

	private void mostrarEstudiantes() throws Exception {
		String content = reports.report1(list);
		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Lista de Estudiantes", JOptionPane.INFORMATION_MESSAGE);
	}

	private void buscarEstudiante() throws Exception {
		String[] opciones = {"Por facultad", "Por carrera"};
		int tipo = JOptionPane.showOptionDialog(null, "Seleccione tipo de búsqueda:", "Buscar Estudiante",
			JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

		if (tipo < 0) return;

		Criterion criterion = null;
		switch (tipo) {
			case 0 -> {
				String faculty = seleccionarFacultad();
				if (faculty == null) return;
				criterion = new FacultyCriterion(faculty);
			}
			case 1 -> {
				String career = seleccionarCarrera();
				if (career == null) return;
				criterion = new ProgramCriterion(career);
			}
		}

		StudentList result = list.search(criterion);
		if (result.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No se encontraron estudiantes.");
		} else {
			JTextArea textArea = new JTextArea(result.toString());
			textArea.setEditable(false);
			textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
			JScrollPane scrollPane = new JScrollPane(textArea);
			scrollPane.setPreferredSize(new Dimension(500, 400));
			JOptionPane.showMessageDialog(this, scrollPane, "Resultados de Búsqueda", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private void eliminarEstudiante() throws Exception {
		StudentNode selected = seleccionarEstudiante();
		if (selected == null) return;

		StudentClass sc = new StudentClass();
		sc.deleteStudent(selected.getIdStudent(), list, tree);
		loadData();
		JOptionPane.showMessageDialog(this, "Estudiante eliminado exitosamente.");
	}

	private void modificarNota() throws Exception {
		StudentNode selected = seleccionarEstudiante();
		if (selected == null) return;

		TreeNode node = tree.findNode(selected.getIdStudent());
		if (node == null) {
			JOptionPane.showMessageDialog(this, "Estudiante no encontrado.");
			return;
		}

		String[] materias = {"Matemática", "Física", "Álgebra", "Química"};
		int subjectOpt = JOptionPane.showOptionDialog(null, "Seleccione materia:", "Modificar Nota",
			JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, materias, materias[0]);

		if (subjectOpt < 0) return;

		String subject;
		Float[] currentGrades;
		switch (subjectOpt) {
			case 0 -> { subject = "Math"; currentGrades = node.getGradesMath(); }
			case 1 -> { subject = "Physic"; currentGrades = node.getGradesPhysic(); }
			case 2 -> { subject = "Algebra"; currentGrades = node.getGradesAlgebra(); }
			default -> { subject = "Quimic"; currentGrades = node.getGradesQuimic(); }
		}

		String[] notasItems = new String[currentGrades.length];
		for (int i = 0; i < currentGrades.length; i++) {
			notasItems[i] = "Nota " + (i + 1) + ": " + currentGrades[i];
		}

		String selectedNota = (String) JOptionPane.showInputDialog(null, "Seleccione nota a modificar:",
			"Notas", JOptionPane.QUESTION_MESSAGE, null, notasItems, notasItems[0]);

		if (selectedNota == null) return;
		int gradeIndex = Integer.parseInt(selectedNota.split(":")[0].replace("Nota ", "")) - 1;

		String newGradeStr = JOptionPane.showInputDialog("Nueva nota (0.0 - 10.0):");
		if (newGradeStr == null || newGradeStr.trim().isEmpty()) return;

		float newGrade;
		try {
			newGrade = Float.parseFloat(newGradeStr.trim());
		} catch (NumberFormatException e) {
			throw new Exception("Debe ingresar un número válido");
		}

		if (newGrade < 0.0 || newGrade > 10.0) {
			throw new IllegalArgumentException("La nota debe estar entre 0.0 y 10.0");
		}

		Float[] updatedGrades = currentGrades.clone();
		updatedGrades[gradeIndex] = newGrade;

		StudentClass sc = new StudentClass();
		sc.updateGrades(selected.getIdStudent(), subject, updatedGrades, list, tree);
		JOptionPane.showMessageDialog(this, "Nota modificada exitosamente.");
	}

	private void consultarNotas() throws Exception {
		StudentNode selected = seleccionarEstudiante();
		if (selected == null) return;

		StudentClass sc = new StudentClass();
		String result = sc.consultGrades(selected.getIdStudent(), tree);

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Notas del Estudiante", JOptionPane.INFORMATION_MESSAGE);
	}

	private void calcularPromedio() throws Exception {
		String[] opciones = {"Promedios individuales", "Mejor promedio", "Peor promedio"};
		int sub = JOptionPane.showOptionDialog(null, "Seleccione opción:", "Calcular Promedio",
			JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

		if (sub < 0) return;

		String result = "";
		switch (sub) {
			case 0 -> result = averages.individualAverages(list, tree);
			case 1 -> result = averages.bestAverage(list, tree);
			case 2 -> result = averages.worstAverage(list, tree);
		}

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Promedios", JOptionPane.INFORMATION_MESSAGE);
	}

	private void ordenarEstudiantes() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para ordenar");
			return;
		}

		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.bubbleSort(array);
		long end = System.nanoTime();

		String result = "Ordenados por bubble sort en " + (end - start) + " ns:\n\n";
		for (int i = 0; i < array.length; i++) {
			result += array[i].getIdStudent() + " - " + array[i].getName() + " " + array[i].getLastName() + "\n";
		}

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Estudiantes Ordenados", JOptionPane.INFORMATION_MESSAGE);
	}

	private void compararBusquedas() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para comparar");
			return;
		}

		StudentNode selected = seleccionarEstudiante();
		if (selected == null) return;

		String result = list.compareSearches(selected.getIdStudent());

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Comparación de Búsquedas", JOptionPane.INFORMATION_MESSAGE);
	}

	private void mostrarArbol() throws Exception {
		if (tree.isEmpty()) {
			JOptionPane.showMessageDialog(this, "El árbol está vacío");
			return;
		}

		StringBuilder sb = new StringBuilder();
		appendInOrder(tree.getRoot(), sb);

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Árbol de Notas", JOptionPane.INFORMATION_MESSAGE);
	}

	private void appendInOrder(TreeNode node, StringBuilder sb) {
		if (node != null) {
			appendInOrder(node.getLeft(), sb);
			sb.append("ID: ").append(node.getIdStudent()).append("\n");
			sb.append("Matemática: ");
			for (float g : node.getGradesMath()) sb.append(g).append(" ");
			sb.append("\nFísica: ");
			for (float g : node.getGradesPhysic()) sb.append(g).append(" ");
			sb.append("\nÁlgebra: ");
			for (float g : node.getGradesAlgebra()) sb.append(g).append(" ");
			sb.append("\nQuímica: ");
			for (float g : node.getGradesQuimic()) sb.append(g).append(" ");
			sb.append("\n\n");
			appendInOrder(node.getRight(), sb);
		}
	}

	private void mostrarReportes() throws Exception {
		String[] opciones = {
			"Listado completo",
			"Promedios individuales",
			"Mejor promedio",
			"Peor promedio",
			"Ranking general"
		};

		int sub = JOptionPane.showOptionDialog(null, "Seleccione reporte:", "Reportes",
			JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

		if (sub < 0) return;

		String content = "";
		String fileName = "";
		switch (sub) {
			case 0 -> { content = reports.report1(list); fileName = "reporte1_listado_completo.txt"; }
			case 1 -> { content = reports.report2(list, tree); fileName = "reporte2_promedios.txt"; }
			case 2 -> { content = reports.report3(list, tree); fileName = "reporte3_mejor.txt"; }
			case 3 -> { content = reports.report4(list, tree); fileName = "reporte4_peor.txt"; }
			case 4 -> { content = reports.report5(list, tree); fileName = "reporte5_ranking.txt"; }
		}

		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));

		int exportar = JOptionPane.showConfirmDialog(this, scrollPane, "Reporte", JOptionPane.YES_NO_OPTION);
		if (exportar == JOptionPane.YES_OPTION) {
			reports.exportToTxt(content, fileName);
			JOptionPane.showMessageDialog(this, "Reporte exportado: " + fileName);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			MainFrame frame = new MainFrame();
			frame.setVisible(true);
		});
	}
}
