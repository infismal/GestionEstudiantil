package BusinessLogic;
import DataAccess.GradesDTO;

public class TreeNode {

	private int idStudent;
	private Float[]gradesMath;
	private Float[]gradesPhysic;
	private Float[]gradesAlgebra;
	private Float[]gradesQuimic;
	private TreeNode left;
	private TreeNode right;
	public Float[] getGradesMath() {
		return gradesMath;
	}

	public void setGradesMath(Float[] gradesMath) {
		this.gradesMath = gradesMath;
	}

	public Float[] getGradesPhysic() {
		return gradesPhysic;
	}

	public void setGradesPhysic(Float[] gradesPhysic) {
		this.gradesPhysic = gradesPhysic;
	}

	public Float[] getGradesAlgebra() {
		return gradesAlgebra;
	}

	public void setGradesAlgebra(Float[] gradesAlgebra) {
		this.gradesAlgebra = gradesAlgebra;
	}

	public Float[] getGradesQuimic() {
		return gradesQuimic;
	}

	public void setGradesQuimic(Float[] gradesQuimic) {
		this.gradesQuimic = gradesQuimic;
	}

	
	public int getIdStudent() {
		return idStudent;
	}

	public void setIdStudent(int idStudent) {
		this.idStudent = idStudent;
	}

	public TreeNode getLeft() {
		return left;
	}

	public void setLeft(TreeNode left) {
		this.left = left;
	}

	public TreeNode getRight() {
		return right;
	}

	public void setRight(TreeNode right) {
		this.right = right;
	}
	
	public TreeNode (StudentClass sc) {
		this.left = null;
		this.right = null;
		this.idStudent = sc.getIdStudent();
		this.gradesMath = sc.getGradesOfMath();
		this.gradesPhysic = sc.getGradesOfPhysic();
		this.gradesAlgebra = sc.getGradesOfAlgebra();
		this.gradesQuimic = sc.getGradesOfQuimic();
	}
}
