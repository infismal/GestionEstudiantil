package BusinessLogic;

import DataAccess.GradesDAO;
import java.util.List;

public class GradesTree {
	private TreeNode root;
	private GradesDAO dao;

	public GradesTree() {
		root = null;
		dao = new GradesDAO();
	}

	public TreeNode getRoot() {
		return root;
	}

	public void setRoot(TreeNode root) {
		this.root = root;
	}

	public GradesDAO getDao() {
		return dao;
	}

	public void setDao(GradesDAO dao) {
		this.dao = dao;
	}

	public boolean isEmpty() {
		return root == null;
	}

	public int insertNodeFromUser(StudentClass student) throws Exception {
		if (student == null) {
			throw new IllegalArgumentException("No se puede insertar un estudiante nulo");
		}
		root = insertRec(root, student);
		return student.getIdStudent();
	}

	public int insertNodeFromDB(StudentClass student) throws Exception {
		if (student == null) {
			throw new IllegalArgumentException("No se puede insertar un estudiante nulo");
		}
		root = insertRec(root, student);
		return student.getIdStudent();
	}

	private TreeNode insertRec(TreeNode current, StudentClass sc) {
		if (current == null) {
			return new TreeNode(sc);
		}

		if (sc.getIdStudent() < current.getIdStudent()) {
			current.setLeft(insertRec(current.getLeft(), sc));
		} else if (sc.getIdStudent() > current.getIdStudent()) {
			current.setRight(insertRec(current.getRight(), sc));
		}

		return current;
	}

	public TreeNode findNode(int idStudent) {
		return searchRec(root, idStudent);
	}

	private TreeNode searchRec(TreeNode current, int wantedIdStudent) {
		if (current == null) {
			return null;
		}

		if (current.getIdStudent() == wantedIdStudent) {
			return current;
		}

		if (wantedIdStudent < current.getIdStudent()) {
			return searchRec(current.getLeft(), wantedIdStudent);
		} else {
			return searchRec(current.getRight(), wantedIdStudent);
		}
	}

	public void deleteNode(int id) throws Exception {
		if (isEmpty()) {
			throw new Exception("No hay estudiantes en el árbol");
		}
		root = deleteRec(root, id);
	}

	private TreeNode deleteRec(TreeNode current, int idStudentToDlt) {
		if (current == null) {
			return null;
		}

		if (idStudentToDlt < current.getIdStudent()) {
			current.setLeft(deleteRec(current.getLeft(), idStudentToDlt));
		} else {
			if (idStudentToDlt > current.getIdStudent()) {
				current.setRight(deleteRec(current.getRight(), idStudentToDlt));
			} else {
				if (current.getLeft() == null && current.getRight() == null) {
					return null;
				}

				if (current.getLeft() == null) {
					return current.getRight();
				}

				if (current.getRight() == null) {
					return current.getLeft();
				}

				TreeNode lowerNode = getLowerNode(current.getRight());
				current.setIdStudent(lowerNode.getIdStudent());
				current.setGradesMath(lowerNode.getGradesMath());
				current.setGradesAlgebra(lowerNode.getGradesAlgebra());
				current.setGradesPhysic(lowerNode.getGradesPhysic());
				current.setGradesChemistry(lowerNode.getGradesChemistry());
				current.setRight(deleteRec(current.getRight(), lowerNode.getIdStudent()));
			}
		}

		return current;
	}

	private TreeNode getLowerNode(TreeNode rightSubTree) {
		while (rightSubTree.getLeft() != null) {
			rightSubTree = rightSubTree.getLeft();
		}
		return rightSubTree;
	}

	public void inOrderPrint(TreeNode node) {
		if (node != null) {
			inOrderPrint(node.getLeft());
			IO.println("ID: " + node.getIdStudent() + " | NOTAS: ");
			IO.print("Matemática: ");
			for (int i = 0; i < node.getGradesMath().length; i++) {
				IO.print(node.getGradesMath()[i] + " ");
			}
			IO.println();
			IO.print("Fisica: ");
			for (int i = 0; i < node.getGradesPhysic().length; i++) {
				IO.print(node.getGradesPhysic()[i] + " ");
			}
			IO.println();
			IO.print("Álgebra: ");
			for (int i = 0; i < node.getGradesAlgebra().length; i++) {
				IO.print(node.getGradesAlgebra()[i] + " ");
			}
			IO.println();
			IO.print("Química: ");
			for (int i = 0; i < node.getGradesChemistry().length; i++) {
				IO.print(node.getGradesChemistry()[i] + " ");
			}
			IO.println();

			inOrderPrint(node.getRight());
		}
	}

	public List<StudentGrades> inOrderGetGrades(TreeNode node, String subject, List<StudentGrades> grades) throws Exception {
		if (subject == null || subject.isEmpty()) {
			throw new IllegalArgumentException("La materia no puede ser nula o vacía");
		}

		StudentGrades temp;
		if (node == null) {
			return grades;
		}
		inOrderGetGrades(node.getLeft(), subject, grades);
		switch (subject) {
			case "Math" -> {
				temp = new StudentGrades(node.getGradesMath(), node.getIdStudent());
				grades.add(temp);
			}
			case "Algebra" -> {
				temp = new StudentGrades(node.getGradesAlgebra(), node.getIdStudent());
				grades.add(temp);
			}
			case "Quimic" -> {
				temp = new StudentGrades(node.getGradesChemistry(), node.getIdStudent());
				grades.add(temp);
			}
			case "Physic" -> {
				temp = new StudentGrades(node.getGradesPhysic(), node.getIdStudent());
				grades.add(temp);
			}
			default -> throw new IllegalArgumentException("Materia inválida: " + subject);
		}
		inOrderGetGrades(node.getRight(), subject, grades);

		return grades;
	}

	public void update(int idStudent, Float[] grades, String subject) throws Exception {
		if (grades == null) {
			throw new IllegalArgumentException("Las notas no pueden ser nulas");
		}

		if (subject == null || subject.isEmpty()) {
			throw new IllegalArgumentException("La materia no puede ser nula o vacía");
		}

		TreeNode nodeModified = findNode(idStudent);
		if (nodeModified == null) throw new Exception("Estudiante no encontrado en el árbol");

		switch (subject) {
			case "Math" -> nodeModified.setGradesMath(grades);
			case "Algebra" -> nodeModified.setGradesAlgebra(grades);
			case "Physic" -> nodeModified.setGradesPhysic(grades);
			case "Quimic" -> nodeModified.setGradesChemistry(grades);
			default -> throw new IllegalArgumentException("No existe la materia: " + subject);
		}
	}
}
