package BusinessLogic;

public class SubjectNode {

	private int idStudent;
	private float[]gradesMath;
	private float[]gradesPhysic;
	private float[]gradesAlgebra;
	private float[]gradesQuimic;
	private SubjectNode left;
	private SubjectNode right;
	public float[] getGradesMath() {
		return gradesMath;
	}

	public void setGradesMath(float[] gradesMath) {
		this.gradesMath = gradesMath;
	}

	public float[] getGradesPhysic() {
		return gradesPhysic;
	}

	public void setGradesPhysic(float[] gradesPhysic) {
		this.gradesPhysic = gradesPhysic;
	}

	public float[] getGradesAlgebra() {
		return gradesAlgebra;
	}

	public void setGradesAlgebra(float[] gradesAlgebra) {
		this.gradesAlgebra = gradesAlgebra;
	}

	public float[] getGradesQuimic() {
		return gradesQuimic;
	}

	public void setGradesQuimic(float[] gradesQuimic) {
		this.gradesQuimic = gradesQuimic;
	}

	
	public int getIdStudent() {
		return idStudent;
	}

	public void setIdStudent(int idStudent) {
		this.idStudent = idStudent;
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
	
	public SubjectNode (int idStudent,float[] gradesMath,float[] gradesPhysic, float[]gradesAlgebra, float[]gradesQuimic) {
		this.left = null;
		this.right = null;
		this.idStudent = idStudent;
		this.gradesMath = gradesMath;
		this.gradesPhysic = gradesPhysic;
		this.gradesAlgebra = gradesAlgebra;
		this.gradesQuimic = gradesQuimic;
	}
}
