package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
import DataAccess.StudentDTO;
import DataAccess.StudentDAO;

public class StudentClass {

	 private Integer IdStudent;
	 private String  Name;
	 private String  LastName;
	 private Integer IdCard;
	 private String  Career;
	 private String  Faculty;
	 private String  State; 
	 private String  CreationDate; 
	 private String  ModifiedDate;
	 private float[] gradesOfMath;
	 private float[] gradesOfPhysic;
	 private float[] gradesOfAlgebra;
	 private float[] gradesOfQuimic;
	 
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
	 public float[] getGradesOfMath() {
		 return gradesOfMath;
	 }
	 public void setGradesOfMath(float[] gradesOfMate) {
		 this.gradesOfMath = gradesOfMate;
	 }
	 public float[] getGradesOfPhysic() {
		 return gradesOfPhysic;
	 }
	 public void setGradesOfPhysic(float[] gradesOfPhysic) {
		 this.gradesOfPhysic = gradesOfPhysic;
	 }
	 public float[] getGradesOfAlgebra() {
		 return gradesOfAlgebra;
	 }
	 public void setGradesOfAlgebra(float[] gradesOfAlgebra) {
		 this.gradesOfAlgebra = gradesOfAlgebra;
	 }
	 public float[] getGradesOfQuimic() {
		 return gradesOfQuimic;
	 }
	 public void setGradesOfQuimic(float[] gradesOfQuimic) {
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
	 public StudentClass(StudentDTO student,GradesDTO grades) {
		 this.IdStudent = student.getIdStudent();
		 this.Name = student.getName();
		 this.LastName = student.getLastName();
		 this.IdCard = student.getIdCard();
		 this.Career = student.getCareer();
		 this.Faculty = student.getState();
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
	 
	 public void createStudent(StudentList list,GradesTree grades) throws Exception {
		 list.insert(this);
		 grades.insertNodeFromUser(this);
		 studentDAO.create(studentDTO);
		 gradesDAO.create(gradesDTO);
	 }
	 
	 public void deleteStudent(int id,StudentList list,GradesTree grades) throws Exception{
		 list.delete(id);
		 grades.deleteNode(id);
		 studentDAO.delete(id);
		 gradesDAO.delete(id);
	 }
}
