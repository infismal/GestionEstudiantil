package BusinessLogic;

public class StudentGrades {

	
	private Float[] grades;
	private int idStudent;
	public Float[] getGrades() {
		return grades;
	}
	public void setGrades(Float[] grades) {
		this.grades = grades;
	}
	public int getIdStudent() {
		return idStudent;
	}
	public void setIdStudent(int idStudent) {
		this.idStudent = idStudent;
	}
	
	public StudentGrades(Float[] grades, int id) {
		this.grades = grades;
		this.idStudent = id;
	}
}
