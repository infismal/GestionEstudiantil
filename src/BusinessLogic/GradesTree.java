package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
public class GradesTree {
	private TreeNode root;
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

	private GradesDAO dao;

	
    public GradesTree() {
        root = null;
        dao = new GradesDAO();
        }

    //CHECK IF THE STUDENT TREE IS EMPTY
    public boolean isEmpty() {
    	return root == null;
    }
    
    
    // INSERT NODE FROM USER
    public int insertNodeFromUser(StudentClass student) throws Exception {
    		root = insertRec(root,student);
       	return student.getIdStudent();
    }
    //INSERT NODE FROM DB
    public int insertNodeFromDB(StudentClass student) throws Exception {
		root = insertRec(root,student);
   	return student.getIdStudent();
}
// cambiado para usar private en variables
    private TreeNode insertRec(TreeNode actual, StudentClass sc) {

        if (actual == null) {
            return new TreeNode(sc);
        }

        if (sc.getIdStudent() < actual.getIdStudent()) {
            actual.setLeft(insertRec(actual.getLeft(), sc));
        } else if (sc.getIdStudent() > actual.getIdStudent()) {
            actual.setRight(insertRec(actual.getRight(), sc));
        }

        return actual;
    }

    
    // SEARCH
    public TreeNode findNode(int idStudent) {
        return searchRec(root, idStudent);
    }

    private TreeNode searchRec(TreeNode actual, int wantedIdStudent) {

        if (actual == null) {
            return null;
        }

        if (actual.getIdStudent() == wantedIdStudent) {
            return actual;
        }

        if (wantedIdStudent < actual.getIdStudent()) {
            return searchRec(actual.getLeft(), wantedIdStudent);
        } else {
            return searchRec(actual.getRight(), wantedIdStudent);
        }
    }

    
    // DELETE
    public void deleteNode(int id)throws Exception {
        root = deleteRec(root, id);
    }

    private TreeNode deleteRec(TreeNode actual, int idStudentToDlt) {
        if (actual == null) {
            return null;
        }

        if (idStudentToDlt < actual.getIdStudent()) {
            actual.setLeft(deleteRec(actual.getLeft(), idStudentToDlt));
        } else {
        	if (idStudentToDlt > actual.getIdStudent()) {
        		actual.setRight(deleteRec(actual.getRight(), idStudentToDlt));
        	} else {

        			// CASO 1: Nodo hoja
        			if (actual.getLeft() == null && actual.getRight() == null) {
        				return null;
        			}

        			// CASO 2: Un solo hijo derecho
        			if (actual.getLeft() == null) {
        				return actual.getRight();
        			}

        			// CASO 2: Un solo hijo izquierdo
        			if (actual.getRight() == null) {
        				return actual.getLeft();
        			}

        			// CASO 3: Dos hijos
        			TreeNode lowerNode = getLowerNode(actual.getRight());
        			actual.setIdStudent(lowerNode.getIdStudent());
        			actual.setGradesMath(lowerNode.getGradesMath());
        			actual.setGradesAlgebra(lowerNode.getGradesAlgebra());
        			actual.setGradesPhysic(lowerNode.getGradesPhysic());
        			actual.setGradesQuimic(lowerNode.getGradesQuimic());
        			actual.setRight(deleteRec(actual.getRight(), lowerNode.getIdStudent()));
        	}
        }

        return actual;
    }

    // GET THE LOWER ID STUDENT FROM THE RIGHT SUBTREE
    private TreeNode getLowerNode(TreeNode rightSubTree) {
        while (rightSubTree.getLeft() != null) {
            rightSubTree = rightSubTree.getLeft();
        }
        return rightSubTree;
    }
    
    public void inOrder(TreeNode node) {
    	if(node != null) {
    		inOrder(node.getLeft());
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
    		for (int i = 0; i < node.getGradesQuimic().length; i++) {
    		    IO.print(node.getGradesQuimic()[i] + " ");
    		}
    		IO.println();
    		
    		inOrder(node.getRight());
    	}
    }
    
    public void update(int idStudent, Float[] grades, String subject) throws Exception {
    	TreeNode nodeModified = findNode(idStudent);
    	switch (subject) {
		case "Math" -> nodeModified.setGradesMath(grades);
		
		case "Algebra" -> nodeModified.setGradesAlgebra(grades);
		
		case "Physic" -> nodeModified.setGradesPhysic(grades);
		
		case "Quimic" -> nodeModified.setGradesQuimic(grades);
		
		default ->
		throw new IllegalArgumentException("No existe la materia." );
		}
    }
}
