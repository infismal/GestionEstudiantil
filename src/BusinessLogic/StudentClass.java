package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.StudentDAO;

public class StudentClass {

	private Integer idStudent; // solo DB (FK en tablas de notas)
	private Integer id; // cédula, identificador único de negocio
	private String name;
	private String lastName;
	private String career;
	private String faculty;
	private String state;
	private String creationDate;
	private String modifiedDate;
	private Double[] gradesOfMath;
	private Double[] gradesOfPhysic;
	private Double[] gradesOfAlgebra;
	private Double[] gradesOfChemistry;

	public Integer getIdStudent() {
		return idStudent;
	}

	public void setIdStudent(Integer idStudent) {
		this.idStudent = idStudent;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getCareer() {
		return career;
	}

	public void setCareer(String career) {
		this.career = career;
	}

	public String getFaculty() {
		return faculty;
	}

	public void setFaculty(String faculty) {
		this.faculty = faculty;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public Double[] getGradesOfMath() {
		return gradesOfMath;
	}

	public void setGradesOfMath(Double[] gradesOfMath) {
		this.gradesOfMath = gradesOfMath;
	}

	public Double[] getGradesOfPhysic() {
		return gradesOfPhysic;
	}

	public void setGradesOfPhysic(Double[] gradesOfPhysic) {
		this.gradesOfPhysic = gradesOfPhysic;
	}

	public Double[] getGradesOfAlgebra() {
		return gradesOfAlgebra;
	}

	public void setGradesOfAlgebra(Double[] gradesOfAlgebra) {
		this.gradesOfAlgebra = gradesOfAlgebra;
	}

	public Double[] getGradesOfChemistry() {
		return gradesOfChemistry;
	}

	public void setGradesOfChemistry(Double[] gradesOfChemistry) {
		this.gradesOfChemistry = gradesOfChemistry;
	}

	public StudentClass(StudentDTO student, GradesDTO grades) {
		this.idStudent = student.getIdStudent();
		this.id = student.getId();
		this.name = student.getName();
		this.lastName = student.getLastName();
		this.career = student.getCareer();
		this.faculty = student.getFaculty();
		this.creationDate = student.getCreationDate();
		this.modifiedDate = student.getModifiedDate();
		this.gradesOfMath = grades.getGradesOfMath();
		this.gradesOfPhysic = grades.getGradesOfPhysic();
		this.gradesOfAlgebra = grades.getGradesOfAlgebra();
		this.gradesOfChemistry = grades.getGradesOfChemistry();
	}

	public StudentClass() {
	}

	public void createStudent(StudentList list, GradesTree grades) throws Exception {
		StudentDAO studentDAO = new StudentDAO();
		GradesDAO gradesDAO = new GradesDAO();

		// Crear estudiante en la DB y obtener el idStudent generado
		int generatedIdStudent = studentDAO.createStudent(id, name, lastName, career, faculty);
		this.idStudent = generatedIdStudent;

		// Insertar en estructuras en memoria
		list.insert(this);
		grades.insertNodeFromDB(this);

		// Crear notas en la DB usando el idStudent generado como FK
		GradesDTO gDto = new GradesDTO();
		gDto.setIdStudent(generatedIdStudent);
		gDto.setGradesOfMath(gradesOfMath);
		gDto.setGradesOfPhysic(gradesOfPhysic);
		gDto.setGradesOfAlgebra(gradesOfAlgebra);
		gDto.setGradesOfChemistry(gradesOfChemistry);
		gradesDAO.create(gDto);
	}

	public void deleteStudent(int id, StudentList list, GradesTree grades) throws Exception {
		StudentDAO studentDAO = new StudentDAO();
		GradesDAO gradesDAO = new GradesDAO();
		GradesTree gradesTree = new GradesTree();

		TreeNode node = gradesTree.findNode(id);
		int dbId = (node != null) ? node.getId() : id;

		list.delete(id);
		grades.deleteNode(id);
		studentDAO.delete(dbId);
		gradesDAO.delete(dbId);
	}

	public void updateGrades(int id, String subject, Double[] newGrades, StudentList list, GradesTree tree)
			throws Exception {
		StudentDAO studentDAO = new StudentDAO();
		GradesDAO gradesDAO = new GradesDAO();

		TreeNode node = tree.findNode(id);
		if (node == null)
			throw new IllegalArgumentException("Estudiante no encontrado");

		int dbId = node.getId();
		studentDAO.update(dbId);
		String newDate = studentDAO.updateDate(dbId);
		gradesDAO.update(dbId, subject, newGrades);
		list.updateStudent(id, newDate);
		tree.update(id, newGrades, subject);
	}

	public String consultGrades(int id, GradesTree tree) throws Exception {
		TreeNode node = tree.findNode(id);
		if (node == null)
			throw new IllegalArgumentException("Estudiante no encontrado");

		StringBuilder sb = new StringBuilder();
		sb.append("Notas del estudiante ID: ").append(id).append("\n");
		sb.append("Matematica:  ");
		for (double g : node.getGradesMath())
			sb.append(String.format("%.2f", g)).append(" |  ");
		sb.append("\nFisica:      ");
		for (double g : node.getGradesPhysic())
			sb.append(String.format("%.2f", g)).append(" |  ");
		sb.append("\nAlgebra:     ");
		for (double g : node.getGradesAlgebra())
			sb.append(String.format("%.2f", g)).append(" |  ");
		sb.append("\nQuimica:     ");
		for (double g : node.getGradesChemistry())
			sb.append(String.format("%.2f", g)).append(" |  ");
		return sb.toString();
	}
}
