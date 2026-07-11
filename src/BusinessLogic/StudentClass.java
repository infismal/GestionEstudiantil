package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.StudentDAO;

public class StudentClass {

	private Integer IdStudent;
	private String Name;
	private String LastName;
	private Integer IdCard;
	private String Career;
	private String Faculty;
	private String State;
	private String CreationDate;
	private String ModifiedDate;
	private Float[] gradesOfMath;
	private Float[] gradesOfPhysic;
	private Float[] gradesOfAlgebra;
	private Float[] gradesOfQuimic;

	private GradesDAO gradesDAO;
	private StudentDAO studentDAO;

	private StudentDTO studentDTO;
	private GradesDTO gradesDTO;

	public Integer getIdStudent() {
		return IdStudent;
	}

	public void setIdStudent(Integer idStudent) {
		IdStudent = idStudent;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getLastName() {
		return LastName;
	}

	public void setLastName(String lastName) {
		LastName = lastName;
	}

	public Integer getIdCard() {
		return IdCard;
	}

	public void setIdCard(Integer idCard) {
		IdCard = idCard;
	}

	public String getCareer() {
		return Career;
	}

	public void setCareer(String career) {
		Career = career;
	}

	public String getFaculty() {
		return Faculty;
	}

	public void setFaculty(String faculty) {
		Faculty = faculty;
	}

	public String getState() {
		return State;
	}

	public void setState(String state) {
		State = state;
	}

	public String getCreationDate() {
		return CreationDate;
	}

	public void setCreationDate(String creationDate) {
		CreationDate = creationDate;
	}

	public String getModifiedDate() {
		return ModifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		ModifiedDate = modifiedDate;
	}

	public Float[] getGradesOfMath() {
		return gradesOfMath;
	}

	public void setGradesOfMath(Float[] gradesOfMate) {
		this.gradesOfMath = gradesOfMate;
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

	public Float[] getGradesOfQuimic() {
		return gradesOfQuimic;
	}

	public void setGradesOfQuimic(Float[] gradesOfQuimic) {
		this.gradesOfQuimic = gradesOfQuimic;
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
		this.IdStudent = student.getIdStudent();
		this.Name = student.getName();
		this.LastName = student.getLastName();
		this.IdCard = student.getIdCard();
		this.Career = student.getCareer();
		this.Faculty = student.getFaculty();
		this.CreationDate = student.getCreationDate();
		this.ModifiedDate = student.getModifiedDate();
		this.gradesOfMath = grades.getGradesOfMath();
		this.gradesOfPhysic = grades.getGradesOfPhysic();
		this.gradesOfAlgebra = grades.getGradesOfAlgebra();
		this.gradesOfQuimic = grades.getGradesOfQuimic();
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

	public void registerGrades(int id, String subject, Float[] newGrades, GradesTree tree) throws Exception {
		TreeNode node = tree.findNode(id);
		if (node == null) throw new Exception("Estudiante no encontrado");

		gradesDAO.update(id, subject, newGrades);
		tree.update(id, newGrades, subject);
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
		for (float g : node.getGradesQuimic()) sb.append(g).append(" ");
		return sb.toString();
	}
}
