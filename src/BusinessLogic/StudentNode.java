package BusinessLogic;


public class StudentNode {

	protected StudentNode Next;
	 private Integer IdStudent;
	 private String  Name;
	 private String  LastName;
	 private Integer IdCard;
	 private String  Career;
	 private String  Faculty;
	 private String  State; 
	 private String  CreationDate; 
	 private String  ModifiedDate;
	 


	 public StudentNode getNext() {
		 return Next;
	 }

	 public void setNext(StudentNode next) {
		 Next = next;
	 }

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

	public StudentNode(StudentClass Student) {
		this.Next = null;
		this.IdStudent = Student.getIdStudent();
		this.Name = Student.getName();
		this.LastName = Student.getLastName();
		this.IdCard = Student.getIdCard();
		this.Career = Student.getCareer();
		this.Faculty = Student.getFaculty();
		this.State = Student.getState();
		this.CreationDate = Student.getCreationDate();
		this.ModifiedDate = Student.getModifiedDate();
	}
	
	protected StudentClass getStudentClass() {
		
		StudentClass  myStudent = new StudentClass();
		
		myStudent.setIdStudent(IdStudent);
		myStudent.setName(Name);
		myStudent.setLastName(LastName);
		myStudent.setIdCard(IdCard);
		myStudent.setCareer(Career);
		myStudent.setFaculty(Faculty);
		myStudent.setState(State);
		myStudent.setCreationDate(CreationDate);
		myStudent.setModifiedDate(ModifiedDate);
		
		return myStudent;
		
	}
	
	
	
}
