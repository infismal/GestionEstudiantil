package BusinessLogic;

public class SubjectNode {

	private int idStudent;
	public int getIdStudent() {
		return idStudent;
	}

	public void setIdStudent(int idStudent) {
		this.idStudent = idStudent;
	}


	public float[] getGrades() {
		return grades;
	}

	public void setGrades(float[] grades) {
		this.grades = grades;
	}

	public SubjectNode getLeft() {
		return left;
	}

	public void setLeft(SubjectNode left) {
		this.left = left;
	}

	public SubjectNode getRight() {
		return right;
	}

	public void setRight(SubjectNode right) {
		this.right = right;
	}

	private float[]grades;
	private SubjectNode left;
	private SubjectNode right;
	
	public SubjectNode (int idStudent,float[] Grades) {
		this.left = null;
		this.right = null;
		this.idStudent = idStudent;
		this.grades = Grades;
	}
}
