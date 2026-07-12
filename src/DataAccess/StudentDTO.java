package DataAccess;

public class StudentDTO {
	
	// Datos básicos del estudiante
    private Integer idStudent;
    private String name;
    private String lastName;
    private Integer idCard;
    private String career;
    private String faculty;
    private String state;
    private String creationDate;
    private String modifiedDate;
   

	// Constructor vacío
    public StudentDTO() {}

    // Constructor completo
    public StudentDTO(Integer idStudent, String name, String lastName, Integer idCard, String program, String faculty, String state,
			String creationDate, String modifiedDate) {
		this.idStudent = idStudent;
		this.name = name;
		this.lastName = lastName;
		this.idCard = idCard;
		this.career = program;
		this.faculty = faculty;
		this.state = state;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
	}
    
    public StudentDTO(Integer idStudent, String name, String lastName, Integer idCard, String program, String faculty) {
        this.idStudent = idStudent;
        this.name = name;
        this.lastName = lastName;
        this.idCard = idCard;
        this.career = program;
        this.faculty = faculty;
    }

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

	@Override
    public String toString() {
        return getClass().getName()
        + "\n IdStudent		: "+ getIdStudent        () 
        + "\n Name        : "+ getName          ()
        + "\n LastName      : "+ getLastName        ()
        + "\n IdCard        : "+ getIdCard          ()
        + "\n Program        : "+ getCareer()
        + "\n Faculty        : "+ getFaculty()
        + "\n State        : "+ getState          ()
        + "\n CreationDate : "+ getCreationDate   ()
        + "\n ModifiedDate : "+ getModifiedDate   ();
    }

}
