package BusinessLogic;

public class StudentNode {

	private StudentNode next;
	private Integer idStudent; // solo DB
	private Integer id; // cédula, identificador único de negocio
	private String name;
	private String lastName;
	private String career;
	private String faculty;
	private String state;
	private String creationDate;
	private String modifiedDate;

	public StudentNode getNext() {
		return next;
	}

	public void setNext(StudentNode next) {
		this.next = next;
	}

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

	public StudentNode(StudentClass student) {
		this.next = null;
		this.idStudent = student.getIdStudent();
		this.id = student.getId();
		this.name = student.getName();
		this.lastName = student.getLastName();
		this.career = student.getCareer();
		this.faculty = student.getFaculty();
		this.state = student.getState();
		this.creationDate = student.getCreationDate();
		this.modifiedDate = student.getModifiedDate();
	}

	protected StudentClass getStudentClass() {
		StudentClass myStudent = new StudentClass();
		myStudent.setIdStudent(idStudent);
		myStudent.setId(id);
		myStudent.setName(name);
		myStudent.setLastName(lastName);
		myStudent.setCareer(career);
		myStudent.setFaculty(faculty);
		myStudent.setState(state);
		myStudent.setCreationDate(creationDate);
		myStudent.setModifiedDate(modifiedDate);
		return myStudent;
	}

}
