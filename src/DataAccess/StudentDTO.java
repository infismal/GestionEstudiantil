package DataAccess;

public class StudentDTO {

	// IdStudent es solo para la DB (auto-increment), id es la cédula (único en lógica)
    private Integer idStudent;
    private Integer id;
    private String name;
    private String lastName;
    private String career;
    private String faculty;
    private String state;
    private String creationDate;
    private String modifiedDate;

    public StudentDTO() {}

    public StudentDTO(Integer idStudent, Integer id, String name, String lastName, String career, String faculty) {
        this.idStudent = idStudent;
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.career = career;
        this.faculty = faculty;
    }

    public StudentDTO(Integer idStudent, Integer id, String name, String lastName, String career, String faculty,
            String state, String creationDate, String modifiedDate) {
        this.idStudent = idStudent;
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.career = career;
        this.faculty = faculty;
        this.state = state;
        this.creationDate = creationDate;
        this.modifiedDate = modifiedDate;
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

	@Override
    public String toString() {
        return getClass().getName()
        + "\n Id          : " + getId()
        + "\n Name        : " + getName()
        + "\n LastName    : " + getLastName()
        + "\n Career      : " + getCareer()
        + "\n Faculty     : " + getFaculty()
        + "\n State       : " + getState()
        + "\n CreationDate: " + getCreationDate()
        + "\n ModifiedDate: " + getModifiedDate();
    }

}
