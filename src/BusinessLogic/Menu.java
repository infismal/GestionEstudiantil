package BusinessLogic;

import DataAccess.*;
import Criteria.*;
import java.util.List;

public class Menu {

	private StudentList list;
	private GradesTree tree;
	private StudentDAO studentDAO;
	private GradesDAO gradesDAO;
	private Reports reports;
	private Averages averages;
	private java.util.Scanner scanner;

	public Menu() {
		list = new StudentList();
		tree = new GradesTree();
		studentDAO = new StudentDAO();
		gradesDAO = new GradesDAO();
		reports = new Reports();
		averages = new Averages();
		scanner = new java.util.Scanner(System.in);
	}

	public void loadData() throws Exception {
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

	public void showMenu() {
		IO.println("\n======== SISTEMA ACADÉMICO ========");
		IO.println("1.  Registrar estudiante");
		IO.println("2.  Mostrar estudiantes");
		IO.println("3.  Buscar estudiante");
		IO.println("4.  Eliminar estudiante");
		IO.println("5.  Registrar/Modificar nota");
		IO.println("6.  Consultar notas");
		IO.println("7.  Calcular promedio");
		IO.println("8.  Ordenar estudiantes");
		IO.println("9.  Comparación de búsquedas");
		IO.println("10. Mostrar árbol");
		IO.println("11. Reportes");
		IO.println("0.  Salir");
		IO.print("Seleccione una opción: ");
	}

	public void start() {
		try {
			loadData();
			IO.println("Datos cargados correctamente. Total: " + list.getCount() + " estudiantes.");
		} catch (Exception e) {
			IO.println("Error al cargar datos: " + e.getMessage());
		}

		int option = -1;
		while (option != 0) {
			showMenu();
			option = readInt();
			try {
				executeOption(option);
			} catch (Exception e) {
				IO.println("Error: " + e.getMessage());
			}
		}
		IO.println("Saliendo del sistema...");
	}

	private void executeOption(int option) throws Exception {
		switch (option) {
			case 1 -> registerStudent();
			case 2 -> IO.println(reports.report1(list));
			case 3 -> searchStudent();
			case 4 -> deleteStudent();
			case 5 -> updateGrades();
			case 6 -> consultGrades();
			case 7 -> showAverages();
			case 8 -> sortStudents();
			case 9 -> compareSearches();
			case 10 -> tree.inOrderPrint(tree.getRoot());
			case 11 -> showReports();
			case 0 -> {
			}
			default -> IO.println("Opción no válida");
		}
	}

	private void registerStudent() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		IO.print("Nombre: ");
		String name = scanner.nextLine();
		IO.print("Apellido: ");
		String lastName = scanner.nextLine();
		IO.print("Cédula: ");
		int idCard = readInt();
		IO.print("Carrera: ");
		String career = scanner.nextLine();
		IO.print("Facultad: ");
		String faculty = scanner.nextLine();

		StudentDTO sDto = new StudentDTO(id, name, lastName, idCard, career, faculty);
		GradesDTO gDto = new GradesDTO();
		gDto.setIdStudent(id);
		gDto.setGradesOfMath(new Float[] { 0f, 0f, 0f, 0f, 0f });
		gDto.setGradesOfPhysic(new Float[] { 0f, 0f, 0f, 0f, 0f });
		gDto.setGradesOfAlgebra(new Float[] { 0f, 0f, 0f, 0f, 0f });
		gDto.setGradesOfChemistry(new Float[] { 0f, 0f, 0f, 0f, 0f });

		StudentClass sc = new StudentClass(sDto, gDto);
		sc.createStudent(list, tree);
		loadData();
		IO.println("Estudiante registrado exitosamente.");
	}

	private void searchStudent() throws Exception {
		IO.println("\n--- BUSCAR ESTUDIANTE ---");
		IO.println("1. Por facultad");
		IO.println("2. Por carrera");
		IO.println("3. Código único mayor a");
		IO.println("4. Código único menor o igual a");
		IO.println("5. Combinar criterios (AND)");
		IO.print("Seleccione: ");
		int sub = readInt();

		Criterion criterion = null;
		switch (sub) {
			case 1 -> {
				IO.print("Facultad: ");
				String faculty = scanner.nextLine();
				criterion = new FacultyCriterion(faculty);
			}
			case 2 -> {
				IO.print("Carrera: ");
				String career = scanner.nextLine();
				criterion = new ProgramCriterion(career);
			}
			case 3 -> {
				IO.print("Código único: ");
				int id = readInt();
				criterion = new GreaterCriterion(id);
			}
			case 4 -> {
				IO.print("Código único: ");
				int id = readInt();
				criterion = new EqualOrLessCriterion(id);
			}
			case 5 -> criterion = buildAndCriteria();
			default -> {
				IO.println("Opción no válida");
				return;
			}
		}

		StudentList result = list.search(criterion);
		if (result.isEmpty()) {
			IO.println("No se encontraron estudiantes.");
		} else {
			IO.println(result);
		}
	}

	private Criterion buildAndCriteria() {
		java.util.List<Criterion> criteria = new java.util.ArrayList<>();
		boolean adding = true;

		while (adding) {
			IO.println("\nAgregar criterio:");
			IO.println("1. Facultad");
			IO.println("2. Carrera");
			IO.println("3. Código único mayor a");
			IO.println("4. Código único menor o igual a");
			IO.println("0. Terminar y buscar");
			IO.print("Seleccione: ");
			int opt = readInt();

			switch (opt) {
				case 1 -> {
					IO.print("Facultad: ");
					String faculty = scanner.nextLine();
					if (faculty.isEmpty()) {
						IO.println("La facultad no puede ser vacía");
						continue;
					}
					criteria.add(new FacultyCriterion(faculty));
				}
				case 2 -> {
					IO.print("Carrera: ");
					String career = scanner.nextLine();
					if (career.isEmpty()) {
						IO.println("La carrera no puede ser vacía");
						continue;
					}
					criteria.add(new ProgramCriterion(career));
				}
				case 3 -> {
					IO.print("Código único: ");
					int id = readInt();
					if (id <= 0) {
						IO.println("El código debe ser mayor a 0");
						continue;
					}
					criteria.add(new GreaterCriterion(id));
				}
				case 4 -> {
					IO.print("Código único: ");
					int id = readInt();
					if (id <= 0) {
						IO.println("El código debe ser mayor a 0");
						continue;
					}
					criteria.add(new EqualOrLessCriterion(id));
				}
				case 0 -> adding = false;
				default -> IO.println("Opción no válida");
			}
		}

		if (criteria.isEmpty())
			return null;
		return new AndCriteria(criteria.toArray(new Criterion[0]));
	}

	private void deleteStudent() throws Exception {
		IO.print("ID del estudiante a eliminar: ");
		int id = readInt();
		StudentClass sc = new StudentClass();
		sc.deleteStudent(id, list, tree);
		IO.println("Estudiante eliminado exitosamente.");
	}

	private void updateGrades() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();

		TreeNode node = tree.findNode(id);
		if (node == null) {
			IO.println("Estudiante no encontrado.");
			return;
		}

		IO.println("\nMaterias disponibles:");
		IO.println("1. Matemática");
		IO.println("2. Física");
		IO.println("3. Álgebra");
		IO.println("4. Química");
		IO.print("Seleccione materia: ");
		int subjectOpt = readInt();

		String subject;
		Float[] currentGrades;
		switch (subjectOpt) {
			case 1 -> {
				subject = "Math";
				currentGrades = node.getGradesMath();
			}
			case 2 -> {
				subject = "Physic";
				currentGrades = node.getGradesPhysic();
			}
			case 3 -> {
				subject = "Algebra";
				currentGrades = node.getGradesAlgebra();
			}
			case 4 -> {
				subject = "Quimic";
				currentGrades = node.getGradesChemistry();
			}
			default -> {
				IO.println("Opción no válida.");
				return;
			}
		}

		IO.println("\nNotas actuales:");
		for (int i = 0; i < currentGrades.length; i++) {
			IO.println((i + 1) + ". " + currentGrades[i]);
		}

		IO.print("Seleccione nota a modificar (1-5): ");
		int gradeIndex = readInt() - 1;
		if (gradeIndex < 0 || gradeIndex >= currentGrades.length) {
			IO.println("Opción no válida.");
			return;
		}

		IO.print("Nueva nota: ");
		Float newGrade = scanner.nextFloat();
		scanner.nextLine();

		if (newGrade < 0.0 || newGrade > 10.0) {
			throw new IllegalArgumentException("La nota debe estar entre 0.0 y 10.0");
		}

		Float[] updatedGrades = currentGrades.clone();
		updatedGrades[gradeIndex] = newGrade;

		StudentClass sc = new StudentClass();
		sc.updateGrades(id, subject, updatedGrades, list, tree);
		IO.println("Nota modificada exitosamente.");
	}

	private void consultGrades() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		StudentClass sc = new StudentClass();
		String result = sc.consultGrades(id, tree);
		IO.println(result);
	}

	private void showAverages() throws Exception {
		IO.println("\n1. Promedios individuales");
		IO.println("2. Mejor promedio");
		IO.println("3. Peor promedio");
		IO.print("Seleccione: ");
		int sub = readInt();
		switch (sub) {
			case 1 -> IO.println(averages.individualAverages(list, tree));
			case 2 -> IO.println(averages.bestAverage(list, tree));
			case 3 -> IO.println(averages.worstAverage(list, tree));
			default -> IO.println("Opción no válida");
		}
	}

	private void sortStudents() throws Exception {
		if (list.isEmpty()) {
			IO.println("No hay estudiantes para ordenar");
			return;
		}

		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.bubbleSort(array);
		long end = System.nanoTime();
		IO.println("Ordenados por bubble sort en " + (end - start) + " ns:");
		for (int i = 0; i < array.length; i++) {
			IO.println(array[i].getIdStudent() + " - " + array[i].getName() + " " + array[i].getLastName());
		}
	}

	private void compareSearches() throws Exception {
		if (list.isEmpty()) {
			IO.println("No hay estudiantes para comparar");
			return;
		}

		IO.print("ID del estudiante: ");
		int id = readInt();
		String result = list.compareSearches(id);
		IO.println(result);
	}

	private void showReports() throws Exception {
		IO.println("\n--- REPORTES ---");
		IO.println("1. Listado completo de estudiantes");
		IO.println("2. Promedios individuales");
		IO.println("3. Estudiante con mejor promedio");
		IO.println("4. Estudiante con peor promedio");
		IO.println("5. Ranking general");
		IO.println("0. Volver");
		IO.print("Seleccione reporte: ");
		int sub = readInt();

		if (sub == 0)
			return;
		if (sub < 1 || sub > 5) {
			IO.println("Opción no válida");
			return;
		}

		String content = "";
		String fileName = "";

		switch (sub) {
			case 1 -> {
				content = reports.report1(list);
				fileName = "reporte1_listado_completo.txt";
			}
			case 2 -> {
				content = reports.report2(list, tree);
				fileName = "reporte2_promedios_individuales.txt";
			}
			case 3 -> {
				content = reports.report3(list, tree);
				fileName = "reporte3_mejor_promedio.txt";
			}
			case 4 -> {
				content = reports.report4(list, tree);
				fileName = "reporte4_peor_promedio.txt";
			}
			case 5 -> {
				content = reports.report5(list, tree);
				fileName = "reporte5_ranking_general.txt";
			}
		}

		IO.println("\n" + content);
		IO.print("¿Exportar a archivo .txt? (s/n): ");
		String confirm = scanner.nextLine();
		if (confirm.equalsIgnoreCase("s")) {
			reports.exportToTxt(content, fileName);
			IO.println("Reporte exportado: " + fileName);
		}
	}

	private int readInt() {
		try {
			return Integer.parseInt(scanner.nextLine());
		} catch (Exception e) {
			return -1;
		}
	}
}