package BusinessLogic;

public class TreeNode {

	private int id; // cédula, identificador único de negocio (orden BST)
	private Double[] gradesMath;
	private Double[] gradesPhysic;
	private Double[] gradesAlgebra;
	private Double[] gradesChemistry;
	private TreeNode left;
	private TreeNode right;

	public Double[] getGradesMath() {
		return gradesMath;
	}

	public void setGradesMath(Double[] gradesMath) {
		this.gradesMath = gradesMath;
	}

	public Double[] getGradesPhysic() {
		return gradesPhysic;
	}

	public void setGradesPhysic(Double[] gradesPhysic) {
		this.gradesPhysic = gradesPhysic;
	}

	public Double[] getGradesAlgebra() {
		return gradesAlgebra;
	}

	public void setGradesAlgebra(Double[] gradesAlgebra) {
		this.gradesAlgebra = gradesAlgebra;
	}

	public Double[] getGradesChemistry() {
		return gradesChemistry;
	}

	public void setGradesChemistry(Double[] gradesChemistry) {
		this.gradesChemistry = gradesChemistry;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public TreeNode(StudentClass sc) {
		this.left = null;
		this.right = null;
		this.id = sc.getId();
		this.gradesMath = sc.getGradesOfMath();
		this.gradesPhysic = sc.getGradesOfPhysic();
		this.gradesAlgebra = sc.getGradesOfAlgebra();
		this.gradesChemistry = sc.getGradesOfChemistry();
	}
}
