import BusinessLogic.*;
import DataAccess.*;
import java.util.List;

public class Menu {

	private StudentList list;
	private GradesTree tree;
	private StudentDAO studentDAO;
	private GradesDAO gradesDAO;
	private Reports reports;
	private java.util.Scanner scanner;

	public Menu() {
		list = new StudentList();
		tree = new GradesTree();
		studentDAO = new StudentDAO();
		gradesDAO = new GradesDAO();
		reports = new Reports();
		scanner = new java.util.Scanner(System.in);
	}

	public void loadData() throws Exception {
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
		IO.println("3.  Buscar estudiante (lineal)");
		IO.println("4.  Eliminar estudiante");
		IO.println("5.  Registrar nota");
		IO.println("6.  Modificar nota");
		IO.println("7.  Consultar notas");
		IO.println("8.  Calcular promedio");
		IO.println("9.  Mostrar ranking");
		IO.println("10. Ordenar estudiantes");
		IO.println("11. Buscar estudiante por código");
		IO.println("12. Mostrar árbol");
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
			case 2 -> IO.println(reports.listStudents(list));
			case 3 -> searchStudentLinear();
			case 4 -> deleteStudent();
			case 5 -> registerGrades();
			case 6 -> updateGrades();
			case 7 -> consultGrades();
			case 8 -> showAverages();
			case 9 -> IO.println(reports.generalRanking(list, tree));
			case 10 -> {
				sortStudents();
				quickSortStudents();
			}
			case 11 -> searchStudentBinary();
			case 12 -> tree.inOrderPrint(tree.getRoot());
			case 0 -> {}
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
		gDto.setGradesOfMath(new Float[]{0f, 0f, 0f, 0f, 0f});
		gDto.setGradesOfPhysic(new Float[]{0f, 0f, 0f, 0f, 0f});
		gDto.setGradesOfAlgebra(new Float[]{0f, 0f, 0f, 0f, 0f});
		gDto.setGradesOfQuimic(new Float[]{0f, 0f, 0f, 0f, 0f});

		StudentClass sc = new StudentClass(sDto, gDto);
		sc.createStudent(list, tree);
		IO.println("Estudiante registrado exitosamente.");
	}

	private void searchStudentLinear() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		String name = list.search(id);
		IO.println("Estudiante encontrado: " + name);
	}

	private void deleteStudent() throws Exception {
		IO.print("ID del estudiante a eliminar: ");
		int id = readInt();
		StudentClass sc = new StudentClass();
		sc.deleteStudent(id, list, tree);
		IO.println("Estudiante eliminado exitosamente.");
	}

	private void registerGrades() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		IO.print("Materia (Math/Physic/Algebra/Quimic): ");
		String subject = scanner.nextLine();
		Float[] grades = new Float[5];
		for (int i = 0; i < 5; i++) {
			IO.print("Nota " + (i + 1) + ": ");
			grades[i] = scanner.nextFloat();
		}
		scanner.nextLine();

		StudentClass sc = new StudentClass();
		sc.registerGrades(id, subject, grades, tree);
		IO.println("Notas registradas exitosamente.");
	}

	private void updateGrades() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		IO.print("Materia (Math/Physic/Algebra/Quimic): ");
		String subject = scanner.nextLine();
		Float[] grades = new Float[5];
		for (int i = 0; i < 5; i++) {
			IO.print("Nota " + (i + 1) + ": ");
			grades[i] = scanner.nextFloat();
		}
		scanner.nextLine();

		StudentClass sc = new StudentClass();
		sc.updateGrades(id, subject, grades, list, tree);
		IO.println("Notas modificadas exitosamente.");
	}

	private void consultGrades() throws Exception {
		IO.print("ID del estudiante: ");
		int id = readInt();
		StudentClass sc = new StudentClass();
		String result = sc.consultGrades(id, tree);
		IO.println(result);
	}

	private void showAverages() {
		IO.println("\n1. Promedios individuales");
		IO.println("2. Mejor promedio");
		IO.println("3. Peor promedio");
		IO.print("Seleccione: ");
		int sub = readInt();
		switch (sub) {
			case 1 -> IO.println(reports.individualAverages(list, tree));
			case 2 -> IO.println(reports.bestAverage(list, tree));
			case 3 -> IO.println(reports.worstAverage(list, tree));
			default -> IO.println("Opción no válida");
		}
	}

	private void sortStudents() {
		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.bubbleSort(array);
		long end = System.nanoTime();
		IO.println("Ordenados por bubble sort en " + (end - start) + " ns:");
		for (int i = 0; i < array.length; i++) {
			IO.println(array[i].getIdStudent() + " - " + array[i].getName() + " " + array[i].getLastName());
		}
	}
	
	private void quickSortStudents() {
		StudentNode[] array = list.toArray();
		long start = System.nanoTime();
		SortedMethod.quickSort(array, 0, array.length-1);
		long end = System.nanoTime();
		IO.println("Ordenados por Quicksort en " + (end - start) + " ns:");
		for (int i = 0; i < array.length; i++) {
			IO.println(array[i].getIdStudent() + " - " + array[i].getName() + " " + array[i].getLastName());
		}
	}

	private void searchStudentBinary() {
		IO.print("ID del estudiante: ");
		int id = readInt();
		String result = list.compareSearches(id);
		IO.println(result);
	}

	private int readInt() {
		try {
			return Integer.parseInt(scanner.nextLine());
		} catch (Exception e) {
			return -1;
		}
	}
}