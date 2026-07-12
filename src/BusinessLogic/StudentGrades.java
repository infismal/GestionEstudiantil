package BusinessLogic;

public class StudentGrades {

	private Float[] grades;
	private int id;

	public Float[] getGrades() {
		return grades;
	}

	public void setGrades(Float[] grades) {
		this.grades = grades;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public StudentGrades(Float[] grades, int id) {
		this.grades = grades;
		this.id = id;
	}
}
