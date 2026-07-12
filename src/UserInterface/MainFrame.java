package UserInterface;

import BusinessLogic.*;
import DataAccess.*;
import Criteria.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MainFrame extends JFrame {

	private static final Color BG_MAIN = new Color(248, 250, 252);
	private static final Color BG_SIDEBAR = new Color(15, 23, 42);
	private static final Color BG_CARD = new Color(255, 255, 255);
	private static final Color BORDER_LIGHT = new Color(226, 232, 240);
	private static final Color TEXT_ON_DARK = new Color(226, 232, 240);
	private static final Color TEXT_MUTED = new Color(148, 163, 184);
	private static final Color TEXT_DARK = new Color(30, 41, 59);
	private static final Color TEXT_CARD_TITLE = new Color(51, 65, 85);
	private static final Color ACCENT = new Color(59, 130, 246);
	private static final Color SIDEBAR_HOVER = new Color(30, 41, 59);

	private StudentList list;
	private GradesTree tree;
	private StudentDAO studentDAO;
	private GradesDAO gradesDAO;
	private Reports reports;
	private Averages averages;
	private JLabel statusLabel;
	private JPanel contentArea;

	public MainFrame() {
		list = new StudentList();
		tree = new GradesTree();
		studentDAO = new StudentDAO();
		gradesDAO = new GradesDAO();
		reports = new Reports();
		averages = new Averages();

		setTitle("Sistema de Gestion Estudiantil");
		setSize(900, 620);
		setMinimumSize(new Dimension(780, 520));
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		getContentPane().setBackground(BG_MAIN);
		setLayout(new BorderLayout());

		try {
			loadData();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage());
		}

		add(createSidebar(), BorderLayout.WEST);
		add(createMainArea(), BorderLayout.CENTER);
	}

	private JPanel createSidebar() {
		JPanel sidebar = new JPanel();
		sidebar.setBackground(BG_SIDEBAR);
		sidebar.setPreferredSize(new Dimension(220, 0));
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
		sidebar.setBorder(new EmptyBorder(0, 0, 0, 0));

		JPanel brand = new JPanel();
		brand.setBackground(BG_SIDEBAR);
		brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
		brand.setBorder(new EmptyBorder(24, 20, 24, 20));
		brand.setMaximumSize(new Dimension(220, 100));

		JLabel logo = new JLabel("\u25C6");
		logo.setFont(new Font("SansSerif", Font.PLAIN, 24));
		logo.setForeground(ACCENT);
		logo.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel appName = new JLabel("Gestion Estudiantil");
		appName.setFont(new Font("SansSerif", Font.BOLD, 15));
		appName.setForeground(TEXT_ON_DARK);
		appName.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel appSub = new JLabel("EPN");
		appSub.setFont(new Font("SansSerif", Font.PLAIN, 11));
		appSub.setForeground(TEXT_MUTED);
		appSub.setAlignmentX(Component.LEFT_ALIGNMENT);

		brand.add(logo);
		brand.add(Box.createVerticalStrut(10));
		brand.add(appName);
		brand.add(Box.createVerticalStrut(2));
		brand.add(appSub);
		sidebar.add(brand);

		JSeparator sep1 = new JSeparator();
		sep1.setMaximumSize(new Dimension(220, 1));
		sep1.setForeground(new Color(51, 65, 85));
		sidebar.add(sep1);
		sidebar.add(Box.createVerticalStrut(12));

		String[][] menuItems = {
			{"\u2795  Registrar", "1"},
			{"\u2795  Mostrar lista", "2"},
			{"\u2795  Buscar", "3"},
			{"\u2795  Eliminar", "4"},
			{"", ""},
			{"\u270E  Modificar nota", "5"},
			{"\u270E  Consultar notas", "6"},
			{"\u270E  Calcular promedio", "7"},
			{"", ""},
			{"\u2699  Ordenar", "8"},
			{"\u2699  Comparar busquedas", "9"},
			{"", ""},
			{"\u25A3  Ver arbol", "10"},
			{"\u25A3  Reportes", "11"}
		};

		for (String[] item : menuItems) {
			if (item[0].isEmpty()) {
				JSeparator sep = new JSeparator();
				sep.setMaximumSize(new Dimension(220, 1));
				sep.setForeground(new Color(51, 65, 85));
				sidebar.add(sep);
				sidebar.add(Box.createVerticalStrut(6));
				continue;
			}
			int idx = Integer.parseInt(item[1]);
			sidebar.add(createSidebarButton(item[0], idx));
			sidebar.add(Box.createVerticalStrut(2));
		}

		sidebar.add(Box.createVerticalGlue());

		JSeparator sep2 = new JSeparator();
		sep2.setMaximumSize(new Dimension(220, 1));
		sep2.setForeground(new Color(51, 65, 85));
		sidebar.add(sep2);

		statusLabel = new JLabel("  " + list.getCount() + " estudiantes");
		statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
		statusLabel.setForeground(TEXT_MUTED);
		statusLabel.setBorder(new EmptyBorder(12, 16, 12, 16));
		statusLabel.setMaximumSize(new Dimension(220, 40));
		sidebar.add(statusLabel);

		return sidebar;
	}

	private JButton createSidebarButton(String text, int optionIndex) {
		JButton btn = new JButton(text) {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				if (getModel().isRollover() || getModel().isPressed()) {
					g2.setColor(SIDEBAR_HOVER);
					g2.fillRoundRect(4, 0, getWidth() - 8, getHeight(), 6, 6);
				}
				g2.dispose();
				super.paintComponent(g);
			}
		};
		btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
		btn.setForeground(TEXT_ON_DARK);
		btn.setHorizontalAlignment(SwingConstants.LEFT);
		btn.setFocusPainted(false);
		btn.setBorderPainted(false);
		btn.setContentAreaFilled(false);
		btn.setOpaque(false);
		btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btn.setMaximumSize(new Dimension(220, 34));
		btn.setPreferredSize(new Dimension(220, 34));
		btn.setBorder(new EmptyBorder(0, 16, 0, 16));
		btn.addActionListener(e -> executeOption(optionIndex));
		return btn;
	}

	private JPanel createMainArea() {
		JPanel main = new JPanel(new BorderLayout());
		main.setBackground(BG_MAIN);

		main.add(createTopBar(), BorderLayout.NORTH);

		contentArea = new JPanel();
		contentArea.setBackground(BG_MAIN);
		contentArea.setLayout(new GridBagLayout());
		contentArea.setBorder(new EmptyBorder(16, 20, 20, 20));
		showDashboard();
		main.add(contentArea, BorderLayout.CENTER);

		return main;
	}

	private JPanel createTopBar() {
		JPanel bar = new JPanel(new BorderLayout());
		bar.setBackground(BG_CARD);
		bar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));
		bar.setPreferredSize(new Dimension(0, 52));

		JLabel title = new JLabel("  Panel de control");
		title.setFont(new Font("SansSerif", Font.BOLD, 14));
		title.setForeground(TEXT_DARK);
		bar.add(title, BorderLayout.WEST);

		JLabel version = new JLabel("v1.0  ");
		version.setFont(new Font("SansSerif", Font.PLAIN, 11));
		version.setForeground(TEXT_MUTED);
		bar.add(version, BorderLayout.EAST);

		return bar;
	}

	private void showDashboard() {
		contentArea.removeAll();
		contentArea.setLayout(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.weightx = 1;
		gbc.weighty = 1;
		gbc.anchor = GridBagConstraints.CENTER;
		contentArea.add(createInfoCard("\u2139", "Estudiantes registrados", String.valueOf(list.getCount()), ACCENT), gbc);
		contentArea.revalidate();
		contentArea.repaint();
	}

	private JPanel createInfoCard(String icon, String label, String value, Color accent) {
		JPanel card = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(BG_CARD);
				g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
				g2.setColor(accent);
				g2.fillRoundRect(0, 0, 4, getHeight(), 2, 2);
				g2.dispose();
			}
		};
		card.setOpaque(false);
		card.setLayout(new BorderLayout());
		card.setBorder(new EmptyBorder(16, 18, 16, 16));
		card.setPreferredSize(new Dimension(200, 90));

		JLabel iconLbl = new JLabel(icon);
		iconLbl.setFont(new Font("SansSerif", Font.PLAIN, 18));
		iconLbl.setForeground(accent);
		card.add(iconLbl, BorderLayout.WEST);

		JPanel textPanel = new JPanel();
		textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
		textPanel.setOpaque(false);

		JLabel valLbl = new JLabel(value);
		valLbl.setFont(new Font("SansSerif", Font.BOLD, 20));
		valLbl.setForeground(TEXT_DARK);
		valLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel lblLbl = new JLabel(label);
		lblLbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
		lblLbl.setForeground(TEXT_MUTED);
		lblLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

		textPanel.add(valLbl);
		textPanel.add(Box.createVerticalStrut(2));
		textPanel.add(lblLbl);
		card.add(textPanel, BorderLayout.CENTER);

		return card;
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

	private void refreshStatus() {
		if (statusLabel != null) {
			statusLabel.setText("  " + list.getCount() + " estudiantes");
		}
	}

	private StudentNode selectStudent() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes registrados");
			return null;
		}

		StudentNode[] array = list.toArray();
		String[] items = new String[array.length];
		for (int i = 0; i < array.length; i++) {
			items[i] = array[i].getId() + " - " + array[i].getName() + " " + array[i].getLastName();
		}

		JList<String> jlist = new JList<>(items);
		jlist.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		jlist.setFont(new Font("Monospaced", Font.PLAIN, 13));
		JScrollPane scrollPane = new JScrollPane(jlist);
		scrollPane.setPreferredSize(new Dimension(380, 280));

		int result = JOptionPane.showConfirmDialog(this, scrollPane, "Seleccione estudiante",
				JOptionPane.OK_CANCEL_OPTION);
		if (result == JOptionPane.OK_OPTION && jlist.getSelectedIndex() >= 0) {
			return array[jlist.getSelectedIndex()];
		}
		return null;
	}

	private String[] getFaculties() {
		Set<String> faculties = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			faculties.add(aux.getFaculty());
			aux = aux.getNext();
		}
		return faculties.toArray(new String[0]);
	}

	private String[] getCareers() {
		Set<String> careers = new HashSet<>();
		StudentNode aux = list.getTop();
		while (aux != null) {
			careers.add(aux.getCareer());
			aux = aux.getNext();
		}
		return careers.toArray(new String[0]);
	}

	private String selectFaculty() {
		String[] faculties = getFaculties();
		if (faculties.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay facultades registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione facultad:",
				"Facultad", JOptionPane.QUESTION_MESSAGE, null, faculties, faculties[0]);
		return selected;
	}

	private String selectCareer() {
		String[] careers = getCareers();
		if (careers.length == 0) {
			JOptionPane.showMessageDialog(this, "No hay carreras registradas");
			return null;
		}
		String selected = (String) JOptionPane.showInputDialog(this, "Seleccione carrera:",
				"Carrera", JOptionPane.QUESTION_MESSAGE, null, careers, careers[0]);
		return selected;
	}

	private Map<String, String[]> getFacultiesCareersEPN() {
		Map<String, String[]> map = new HashMap<>();
		map.put("Ciencias", new String[]{"Economia", "Fisica", "Matematica", "Matematica Aplicada"});
		map.put("Ciencias Administrativas", new String[]{"Administracion de Empresas", "Ingenieria de la Produccion"});
		map.put("Geologia y Petroleos", new String[]{"Geologia", "Petroleos"});
		map.put("Ingenieria Civil y Ambiental", new String[]{"Ingenieria Ambiental", "Ingenieria Civil"});
		map.put("Ingenieria Electrica y Electronica", new String[]{"Electricidad", "Electronica y Automatizacion",
				"Tecnologias de la Informacion", "Telecomunicaciones"});
		map.put("Ingenieria Mecanica", new String[]{"Materiales", "Mecanica", "Mecatronica"});
		map.put("Ingenieria Quimica y Agroindustria", new String[]{"Agroindustria", "Ingenieria Quimica"});
		map.put("Ingenieria de Sistemas", new String[]{"Computacion", "Ciencia de Datos e Inteligencia Artificial",
				"Software", "Sistemas de Informacion"});
		return map;
	}

	private void executeOption(int option) {
		try {
			switch (option) {
				case 1 -> registerStudent();
				case 2 -> showStudents();
				case 3 -> searchStudent();
				case 4 -> deleteStudent();
				case 5 -> updateGrade();
				case 6 -> consultGrades();
				case 7 -> calculateAverage();
				case 8 -> sortStudents();
				case 9 -> compareSearches();
				case 10 -> showTree();
				case 11 -> showReports();
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
		}
	}

	private void registerStudent() throws Exception {
		JTextField idField = new JTextField();
		JTextField nameField = new JTextField();
		JTextField lastNameField = new JTextField();
		JTextField idCardField = new JTextField();

		Map<String, String[]> facultiesCareers = getFacultiesCareersEPN();
		String[] faculties = facultiesCareers.keySet().toArray(new String[0]);

		JComboBox<String> facultyCombo = new JComboBox<>(faculties);
		JComboBox<String> careerCombo = new JComboBox<>(facultiesCareers.get(faculties[0]));

		facultyCombo.addActionListener(e -> {
			String selectedFaculty = (String) facultyCombo.getSelectedItem();
			String[] careers = facultiesCareers.get(selectedFaculty);
			careerCombo.removeAllItems();
			for (String c : careers) {
				careerCombo.addItem(c);
			}
		});

		Object[] message = {
			"Cedula:", idCardField,
			"Nombre:", nameField,
			"Apellido:", lastNameField,
			"Facultad:", facultyCombo,
			"Carrera:", careerCombo
		};

		int option = JOptionPane.showConfirmDialog(this, message, "Registrar Estudiante", JOptionPane.OK_CANCEL_OPTION);
		if (option == JOptionPane.OK_OPTION) {
			int id;
			try {
				id = Integer.parseInt(idCardField.getText().trim());
			} catch (NumberFormatException e) {
				throw new Exception("La cedula debe ser un numero entero valido");
			}

			String career = careerCombo.getSelectedItem().toString();
			String faculty = facultyCombo.getSelectedItem().toString();

			StudentDTO sDto = new StudentDTO(0, id, nameField.getText(), lastNameField.getText(), career, faculty);
			GradesDTO gDto = new GradesDTO();
			gDto.setGradesOfMath(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfPhysic(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfAlgebra(new Float[]{0f, 0f, 0f, 0f, 0f});
			gDto.setGradesOfChemistry(new Float[]{0f, 0f, 0f, 0f, 0f});

			StudentClass sc = new StudentClass(sDto, gDto);
			sc.createStudent(list, tree);
			loadData();
			refreshStatus();
			showDashboard();
			JOptionPane.showMessageDialog(this, "Estudiante registrado exitosamente.");
		}
	}

	private void showStudents() throws Exception {
		String content = reports.report1(list);
		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Lista de Estudiantes", JOptionPane.INFORMATION_MESSAGE);
	}

	private void searchStudent() throws Exception {
		String[] options = {"Por facultad", "Por carrera", "Por ID"};
		int type = JOptionPane.showOptionDialog(this, "Seleccione tipo de busqueda:", "Buscar Estudiante",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (type < 0) return;

		if (type == 2) {
			String input = JOptionPane.showInputDialog(this, "Ingrese el ID (cedula):", "Buscar por ID",
					JOptionPane.QUESTION_MESSAGE);
			if (input == null || input.trim().isEmpty()) return;

			int id;
			try {
				id = Integer.parseInt(input.trim());
			} catch (NumberFormatException e) {
				throw new Exception("El ID debe ser un numero entero valido");
			}

			StudentNode result = list.binarySearch(id);
			if (result == null) {
				JOptionPane.showMessageDialog(this, "No se encontro ningun estudiante con ese ID.");
			} else {
				String info = "ID: " + result.getId() + "\n"
						+ "Nombre: " + result.getName() + " " + result.getLastName() + "\n"
						+ "Facultad: " + result.getFaculty() + "\n"
						+ "Carrera: " + result.getCareer() + "\n"
						+ "Fecha de creacion: " + result.getCreationDate() + "\n"
						+ "Fecha de modificacion: " + result.getModifiedDate();
				JOptionPane.showMessageDialog(this, info, "Estudiante Encontrado", JOptionPane.INFORMATION_MESSAGE);
			}
			return;
		}

		Criterion criterion = null;
		switch (type) {
			case 0 -> {
				String faculty = selectFaculty();
				if (faculty == null) return;
				criterion = new FacultyCriterion(faculty);
			}
			case 1 -> {
				String career = selectCareer();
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
			JOptionPane.showMessageDialog(this, scrollPane, "Resultados de Busqueda", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private void deleteStudent() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null) return;

		int confirm = JOptionPane.showConfirmDialog(this,
				"Eliminar a " + selected.getName() + " " + selected.getLastName() + "?",
				"Confirmar eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (confirm != JOptionPane.YES_OPTION) return;

		StudentClass sc = new StudentClass();
		sc.deleteStudent(selected.getId(), list, tree);
		loadData();
		refreshStatus();
		showDashboard();
		JOptionPane.showMessageDialog(this, "Estudiante eliminado exitosamente.");
	}

	private void updateGrade() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null) return;

		TreeNode node = tree.findNode(selected.getId());
		if (node == null) {
			JOptionPane.showMessageDialog(this, "Estudiante no encontrado.");
			return;
		}

		String[] subjects = {"Matematica", "Fisica", "Algebra", "Quimica"};
		int subjectOpt = JOptionPane.showOptionDialog(this, "Seleccione materia:", "Modificar Nota",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, subjects, subjects[0]);

		if (subjectOpt < 0) return;

		String subject;
		Float[] currentGrades;
		switch (subjectOpt) {
			case 0 -> { subject = "Math"; currentGrades = node.getGradesMath(); }
			case 1 -> { subject = "Physic"; currentGrades = node.getGradesPhysic(); }
			case 2 -> { subject = "Algebra"; currentGrades = node.getGradesAlgebra(); }
			default -> { subject = "Chemistry"; currentGrades = node.getGradesChemistry(); }
		}

		String[] gradeItems = new String[currentGrades.length];
		for (int i = 0; i < currentGrades.length; i++) {
			gradeItems[i] = "Nota " + (i + 1) + ": " + currentGrades[i];
		}

		String selectedGrade = (String) JOptionPane.showInputDialog(this, "Seleccione nota a modificar:",
				"Notas", JOptionPane.QUESTION_MESSAGE, null, gradeItems, gradeItems[0]);

		if (selectedGrade == null) return;
		int gradeIndex = Integer.parseInt(selectedGrade.split(":")[0].replace("Nota ", "")) - 1;

		String newGradeStr = JOptionPane.showInputDialog(this, "Nueva nota (0.0 - 10.0):");
		if (newGradeStr == null || newGradeStr.trim().isEmpty()) return;

		float newGrade;
		try {
			newGrade = Float.parseFloat(newGradeStr.trim());
		} catch (NumberFormatException e) {
			throw new Exception("Debe ingresar un numero valido");
		}

		if (newGrade < 0.0 || newGrade > 10.0) {
			throw new IllegalArgumentException("La nota debe estar entre 0.0 y 10.0");
		}

		Float[] updatedGrades = currentGrades.clone();
		updatedGrades[gradeIndex] = newGrade;

		StudentClass sc = new StudentClass();
		sc.updateGrades(selected.getId(), subject, updatedGrades, list, tree);
		JOptionPane.showMessageDialog(this, "Nota modificada exitosamente.");
	}

	private void consultGrades() throws Exception {
		StudentNode selected = selectStudent();
		if (selected == null) return;

		StudentClass sc = new StudentClass();
		String result = sc.consultGrades(selected.getId(), tree);

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Notas del Estudiante", JOptionPane.INFORMATION_MESSAGE);
	}

	private void calculateAverage() throws Exception {
		String[] options = {"Promedios individuales", "Mejor promedio", "Peor promedio"};
		int sub = JOptionPane.showOptionDialog(this, "Seleccione opcion:", "Calcular Promedio",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (sub < 0) return;

		String result;
		switch (sub) {
			case 0 -> result = averages.individualAverages(list, tree);
			case 1 -> result = averages.bestAverage(list, tree);
			default -> result = averages.worstAverage(list, tree);
		}

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Promedios", JOptionPane.INFORMATION_MESSAGE);
	}

	private void sortStudents() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para ordenar");
			return;
		}

		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.bubbleSort(array);
		long end = System.nanoTime();

		StringBuilder sb = new StringBuilder();
		sb.append("Ordenados por bubble sort en ").append(end - start).append(" ns:\n\n");
		for (int i = array.length - 1; i >= 0; i--) {
			sb.append(array[i].getId()).append(" - ")
					.append(array[i].getName()).append(" ").append(array[i].getLastName()).append("\n");
		}

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Estudiantes Ordenados", JOptionPane.INFORMATION_MESSAGE);
	}

	private void compareSearches() throws Exception {
		if (list.isEmpty()) {
			JOptionPane.showMessageDialog(this, "No hay estudiantes para comparar");
			return;
		}

		StudentNode selected = selectStudent();
		if (selected == null) return;

		String result = list.compareSearches(selected.getId());

		JTextArea textArea = new JTextArea(result);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JOptionPane.showMessageDialog(this, textArea, "Comparacion de Busquedas", JOptionPane.INFORMATION_MESSAGE);
	}

	private void showTree() throws Exception {
		if (tree.isEmpty()) {
			JOptionPane.showMessageDialog(this, "El arbol esta vacio");
			return;
		}

		StringBuilder sb = new StringBuilder();
		appendInOrder(tree.getRoot(), sb);

		JTextArea textArea = new JTextArea(sb.toString());
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));
		JOptionPane.showMessageDialog(this, scrollPane, "Arbol de Notas", JOptionPane.INFORMATION_MESSAGE);
	}

	private void appendInOrder(TreeNode node, StringBuilder sb) {
		if (node != null) {
			appendInOrder(node.getLeft(), sb);
			sb.append("ID: ").append(node.getId()).append("\n");
			sb.append("Matematica: ");
			for (float g : node.getGradesMath()) sb.append(g).append(" ");
			sb.append("\nFisica: ");
			for (float g : node.getGradesPhysic()) sb.append(g).append(" ");
			sb.append("\nAlgebra: ");
			for (float g : node.getGradesAlgebra()) sb.append(g).append(" ");
			sb.append("\nQuimica: ");
			for (float g : node.getGradesChemistry()) sb.append(g).append(" ");
			sb.append("\n\n");
			appendInOrder(node.getRight(), sb);
		}
	}

	private void showReports() throws Exception {
		String[] options = {
			"Listado completo",
			"Promedios individuales",
			"Mejor promedio",
			"Peor promedio",
			"Ranking general"
		};

		int sub = JOptionPane.showOptionDialog(this, "Seleccione reporte:", "Reportes",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (sub < 0) return;

		String content;
		String fileName;
		switch (sub) {
			case 0 -> { content = reports.report1(list); fileName = "reporte1_listado_completo.txt"; }
			case 1 -> { content = reports.report2(list, tree); fileName = "reporte2_promedios.txt"; }
			case 2 -> { content = reports.report3(list, tree); fileName = "reporte3_mejor.txt"; }
			case 3 -> { content = reports.report4(list, tree); fileName = "reporte4_peor.txt"; }
			default -> { content = reports.report5(list, tree); fileName = "reporte5_ranking.txt"; }
		}

		JTextArea textArea = new JTextArea(content);
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setPreferredSize(new Dimension(500, 400));

		int exportChoice = JOptionPane.showConfirmDialog(this, scrollPane, "Reporte", JOptionPane.YES_NO_OPTION);
		if (exportChoice == JOptionPane.YES_OPTION) {
			reports.exportToTxt(content, fileName);
			JOptionPane.showMessageDialog(this, "Reporte exportado: " + fileName);
		}
	}
}
