package BusinessLogic;

public class TreeNode {

	private int id; // cédula, identificador único de negocio (orden BST)
	private int idStudent; // solo DB FK
	private Float[] gradesMath;
	private Float[] gradesPhysic;
	private Float[] gradesAlgebra;
	private Float[] gradesChemistry;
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

	public Float[] getGradesChemistry() {
		return gradesChemistry;
	}

	public void setGradesChemistry(Float[] gradesChemistry) {
		this.gradesChemistry = gradesChemistry;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public TreeNode(StudentClass sc) {
		this.left = null;
		this.right = null;
		this.id = sc.getId();
		this.idStudent = sc.getIdStudent();
		this.gradesMath = sc.getGradesOfMath();
		this.gradesPhysic = sc.getGradesOfPhysic();
		this.gradesAlgebra = sc.getGradesOfAlgebra();
		this.gradesChemistry = sc.getGradesOfChemistry();
	}
}
