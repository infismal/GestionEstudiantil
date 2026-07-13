package BusinessLogic;

import java.util.List;

public class GradesTree {
	private TreeNode root;

	public GradesTree() {
		root = null;
	}

	public TreeNode getRoot() {
		return root;
	}

	public boolean isEmpty() {
		return root == null;
	}

	public int insertNodeFromDB(StudentClass student) throws IllegalArgumentException {
		if (student == null) {
			throw new IllegalArgumentException("No se puede insertar un estudiante nulo");
		}
		root = insertRec(root, student);
		return student.getId();
	}

	private TreeNode insertRec(TreeNode current, StudentClass sc) {
		if (current == null) {
			return new TreeNode(sc);
		}

		if (sc.getId() < current.getId()) {
			current.setLeft(insertRec(current.getLeft(), sc));
		} else if (sc.getId() > current.getId()) {
			current.setRight(insertRec(current.getRight(), sc));
		}

		return current;
	}

	public TreeNode findNode(int id) {
		return searchRec(root, id);
	}

	private TreeNode searchRec(TreeNode current, int wantedId) {
		if (current == null) {
			return null;
		}

		if (current.getId() == wantedId) {
			return current;
		}

		if (wantedId < current.getId()) {
			return searchRec(current.getLeft(), wantedId);
		} else {
			return searchRec(current.getRight(), wantedId);
		}
	}

	public void deleteNode(int id) throws IllegalArgumentException {
		if (isEmpty()) {
			throw new IllegalArgumentException("No hay estudiantes en el arbol");
		}
		root = deleteRec(root, id);
	}

	private TreeNode deleteRec(TreeNode current, int idToDlt) {
		if (current == null) {
			return null;
		}

		if (idToDlt < current.getId()) {
			current.setLeft(deleteRec(current.getLeft(), idToDlt));
		} else {
			if (idToDlt > current.getId()) {
				current.setRight(deleteRec(current.getRight(), idToDlt));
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
				current.setId(lowerNode.getId());
				current.setGradesMath(lowerNode.getGradesMath());
				current.setGradesAlgebra(lowerNode.getGradesAlgebra());
				current.setGradesPhysic(lowerNode.getGradesPhysic());
				current.setGradesChemistry(lowerNode.getGradesChemistry());
				current.setRight(deleteRec(current.getRight(), lowerNode.getId()));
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
			IO.println("ID: " + node.getId() + " | NOTAS: ");
			IO.print("Matematica: ");
			for (int i = 0; i < node.getGradesMath().length; i++) {
				IO.print(node.getGradesMath()[i] + " ");
			}
			IO.println();
			IO.print("Fisica: ");
			for (int i = 0; i < node.getGradesPhysic().length; i++) {
				IO.print(node.getGradesPhysic()[i] + " ");
			}
			IO.println();
			IO.print("Algebra: ");
			for (int i = 0; i < node.getGradesAlgebra().length; i++) {
				IO.print(node.getGradesAlgebra()[i] + " ");
			}
			IO.println();
			IO.print("Quimica: ");
			for (int i = 0; i < node.getGradesChemistry().length; i++) {
				IO.print(node.getGradesChemistry()[i] + " ");
			}
			IO.println();

			inOrderPrint(node.getRight());
		}
	}

	public List<StudentGrades> inOrderGetGrades(TreeNode node, String subject, List<StudentGrades> grades)
			throws IllegalArgumentException {
		if (subject == null || subject.isEmpty()) {
			throw new IllegalArgumentException("La materia no puede ser nula o vacia");
		}

		StudentGrades temp;
		if (node == null) {
			return grades;
		}
		inOrderGetGrades(node.getLeft(), subject, grades);
		switch (subject) {
			case "Math" -> {
				temp = new StudentGrades(node.getGradesMath(), node.getId());
				grades.add(temp);
			}
			case "Algebra" -> {
				temp = new StudentGrades(node.getGradesAlgebra(), node.getId());
				grades.add(temp);
			}
			case "Chemistry" -> {
				temp = new StudentGrades(node.getGradesChemistry(), node.getId());
				grades.add(temp);
			}
			case "Physic" -> {
				temp = new StudentGrades(node.getGradesPhysic(), node.getId());
				grades.add(temp);
			}
			default -> throw new IllegalArgumentException("Materia invalida: " + subject);
		}
		inOrderGetGrades(node.getRight(), subject, grades);

		return grades;
	}

	public void update(int id, Double[] grades, String subject) throws IllegalArgumentException {
		if (grades == null) {
			throw new IllegalArgumentException("Las notas no pueden ser nulas");
		}

		if (subject == null || subject.isEmpty()) {
			throw new IllegalArgumentException("La materia no puede ser nula o vacia");
		}

		TreeNode nodeModified = findNode(id);
		if (nodeModified == null)
			throw new IllegalArgumentException("Estudiante no encontrado en el arbol");

		switch (subject) {
			case "Math" -> nodeModified.setGradesMath(grades);
			case "Algebra" -> nodeModified.setGradesAlgebra(grades);
			case "Physic" -> nodeModified.setGradesPhysic(grades);
			case "Chemistry" -> nodeModified.setGradesChemistry(grades);
			default -> throw new IllegalArgumentException("No existe la materia: " + subject);
		}
	}
}
