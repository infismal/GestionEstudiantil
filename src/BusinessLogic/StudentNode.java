package BusinessLogic;

public class StudentNode {

	private StudentNode next;
	private Integer idStudent;
	private Integer id;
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

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getLastName() {
		return lastName;
	}

	public String getCareer() {
		return career;
	}

	public String getFaculty() {
		return faculty;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	/**
	 * Constructor que crea un nodo de estudiante a partir de un objeto StudentClass.
	 *
	 * @param student el objeto StudentClass con los datos del estudiante
	 */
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
