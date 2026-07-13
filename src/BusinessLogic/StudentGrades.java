package BusinessLogic;

public class StudentGrades {

	private Double[] grades;
	private int id;

	public Double[] getGrades() {
		return grades;
	}

	public void setGrades(Double[] grades) {
		this.grades = grades;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public StudentGrades(Double[] grades, int id) {
		this.grades = grades;
		this.id = id;
	}
}
