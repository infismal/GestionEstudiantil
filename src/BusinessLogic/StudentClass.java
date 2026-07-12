package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.StudentDAO;

public class StudentClass {

	private Integer idStudent;
	private String name;
	private String lastName;
	private Integer idCard;
	private String career;
	private String faculty;
	private String state;
	private String creationDate;
	private String modifiedDate;
	private Float[] gradesOfMath;
	private Float[] gradesOfPhysic;
	private Float[] gradesOfAlgebra;
	private Float[] gradesOfChemistry;

	private GradesDAO gradesDAO;
	private StudentDAO studentDAO;

	private StudentDTO studentDTO;
	private GradesDTO gradesDTO;

	public Integer getIdStudent() {
		return idStudent;
	}

	public void setIdStudent(Integer idStudent) {
		this.idStudent = idStudent;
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

	public Integer getIdCard() {
		return idCard;
	}

	public void setIdCard(Integer idCard) {
		this.idCard = idCard;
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

	public Float[] getGradesOfMath() {
		return gradesOfMath;
	}

	public void setGradesOfMath(Float[] gradesOfMath) {
		this.gradesOfMath = gradesOfMath;
	}

	public Float[] getGradesOfPhysic() {
		return gradesOfPhysic;
	}

	public void setGradesOfPhysic(Float[] gradesOfPhysic) {
		this.gradesOfPhysic = gradesOfPhysic;
	}

	public Float[] getGradesOfAlgebra() {
		return gradesOfAlgebra;
	}

	public void setGradesOfAlgebra(Float[] gradesOfAlgebra) {
		this.gradesOfAlgebra = gradesOfAlgebra;
	}

	public Float[] getGradesOfChemistry() {
		return gradesOfChemistry;
	}

	public void setGradesOfChemistry(Float[] gradesOfChemistry) {
		this.gradesOfChemistry = gradesOfChemistry;
	}

	public GradesDAO getGradesDAO() {
		return gradesDAO;
	}

	public void setGradesDAO(GradesDAO gradesDAO) {
		this.gradesDAO = gradesDAO;
	}

	public StudentDAO getStudentDAO() {
		return studentDAO;
	}

	public void setStudentDAO(StudentDAO studentDAO) {
		this.studentDAO = studentDAO;
	}

	public StudentDTO getStudentDTO() {
		return studentDTO;
	}

	public void setStudentDTO(StudentDTO studentDTO) {
		this.studentDTO = studentDTO;
	}

	public GradesDTO getGradesDTO() {
		return gradesDTO;
	}

	public void setGradesDTO(GradesDTO gradesDTO) {
		this.gradesDTO = gradesDTO;
	}

	public StudentClass(StudentDTO student, GradesDTO grades) {
		this.idStudent = student.getIdStudent();
		this.name = student.getName();
		this.lastName = student.getLastName();
		this.idCard = student.getIdCard();
		this.career = student.getCareer();
		this.faculty = student.getFaculty();
		this.creationDate = student.getCreationDate();
		this.modifiedDate = student.getModifiedDate();
		this.gradesOfMath = grades.getGradesOfMath();
		this.gradesOfPhysic = grades.getGradesOfPhysic();
		this.gradesOfAlgebra = grades.getGradesOfAlgebra();
		this.gradesOfChemistry = grades.getGradesOfChemistry();
		this.studentDAO = new StudentDAO();
		this.gradesDAO = new GradesDAO();
		this.studentDTO = student;
		this.gradesDTO = grades;
	}

	public StudentClass() {
		this.studentDAO = new StudentDAO();
		this.gradesDAO = new GradesDAO();
	}

	public void createStudent(StudentList list, GradesTree grades) throws Exception {
		list.insert(this);
		grades.insertNodeFromUser(this);
		studentDAO.create(studentDTO);
		gradesDAO.create(gradesDTO);
	}

	public void deleteStudent(int id, StudentList list, GradesTree grades) throws Exception {
		list.delete(id);
		grades.deleteNode(id);
		studentDAO.delete(id);
		gradesDAO.delete(id);
	}

	public void updateStudent(StudentList list, GradesTree grades, int id, String subject, Float[] subjectGrades)
			throws Exception {
		studentDAO.update(id);
		String newDate = studentDAO.updateDate(id);
		IO.println(newDate);
		gradesDAO.update(id, subject, subjectGrades);
		list.updateStudent(id, newDate);
		grades.update(id, subjectGrades, subject);
	}

	public void updateGrades(int id, String subject, Float[] newGrades, StudentList list, GradesTree tree)
			throws Exception {
		TreeNode node = tree.findNode(id);
		if (node == null) throw new Exception("Estudiante no encontrado");

		studentDAO.update(id);
		String newDate = studentDAO.updateDate(id);
		gradesDAO.update(id, subject, newGrades);
		list.updateStudent(id, newDate);
		tree.update(id, newGrades, subject);
	}

	public String consultGrades(int id, GradesTree tree) throws Exception {
		TreeNode node = tree.findNode(id);
		if (node == null) throw new Exception("Estudiante no encontrado");

		StringBuilder sb = new StringBuilder();
		sb.append("Notas del estudiante ID: ").append(id).append("\n");
		sb.append("Matemática:  ");
		for (float g : node.getGradesMath()) sb.append(g).append(" ");
		sb.append("\nFísica:      ");
		for (float g : node.getGradesPhysic()) sb.append(g).append(" ");
		sb.append("\nÁlgebra:     ");
		for (float g : node.getGradesAlgebra()) sb.append(g).append(" ");
		sb.append("\nQuímica:     ");
		for (float g : node.getGradesChemistry()) sb.append(g).append(" ");
		return sb.toString();
	}
}
