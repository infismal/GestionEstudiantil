package BusinessLogic;

public class GradesTree {
	private TreeNode root;

	/**
	 * Constructor que inicializa un arbol de notas vacio.
	 */
	public GradesTree() {
		root = null;
	}

	public TreeNode getRoot() {
		return root;
	}

	public boolean isEmpty() {
		return root == null;
	}

	/**
	 * Inserta un nodo de estudiante en el arbol binario de busqueda.
	 *
	 * @param student el objeto StudentClass con los datos del estudiante
	 * @return la cedula del estudiante insertado
	 * @throws IllegalArgumentException si el parametro student es null
	 */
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

	/**
	 * Busca un nodo en el arbol por su ID de estudiante.
	 *
	 * @param id la cedula del estudiante a buscar
	 * @return el TreeNode encontrado, o null si no existe
	 */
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

	/**
	 * Elimina un nodo del arbol por su ID de estudiante.
	 *
	 * @param id la cedula del estudiante a eliminar
	 * @throws IllegalArgumentException si el arbol esta vacio
	 */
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

	/**
	 * Actualiza las notas de una materia especifica para un estudiante en el arbol.
	 *
	 * @param id      la cedula del estudiante
	 * @param grades  el nuevo arreglo de notas a asignar
	 * @param subject el nombre de la materia (Math, Algebra, Physic, Chemistry)
	 * @throws IllegalArgumentException si las notas son null, la materia es null o vacia,
	 *         o si el estudiante no es encontrado en el arbol
	 */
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
