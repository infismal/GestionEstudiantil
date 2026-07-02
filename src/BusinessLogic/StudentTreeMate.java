package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
public class StudentTreeMate {
	private SubjectNode root;
	public SubjectNode getRoot() {
		return root;
	}

	public void setRoot(SubjectNode root) {
		this.root = root;
	}

	public GradesDAO getDao() {
		return dao;
	}

	public void setDao(GradesDAO dao) {
		this.dao = dao;
	}

	private GradesDAO dao;

	
    public StudentTreeMate() {
        root = null;
        dao = new GradesDAO();
        }

    //CHECK IF THE STUDENT TREE IS EMPTY
    public boolean isEmpty() {
    	return root == null;
    }
    
    
    // INSERT NODE FROM USER
    public int insertNodeFromUser(GradesDTO grades) throws Exception {
    		root = insertRec(root,grades.getIdStudent(), grades.getGradesOfMate());
    		dao.create(grades);
       	return grades.getIdStudent();
    }
    //INSERT NODE FROM DB
    public int insertNodeFromDB(GradesDTO grades) throws Exception {
		root = insertRec(root,grades.getIdStudent(), grades.getGradesOfMate());
   	return grades.getIdStudent();
}
// cambiado para usar private en variables
    private SubjectNode insertRec(SubjectNode actual, int newIdStudent, float[] grades) {

        if (actual == null) {
            return new SubjectNode(newIdStudent,grades);
        }

        if (newIdStudent < actual.getIdStudent()) {
            actual.setLeft(insertRec(actual.getLeft(), newIdStudent,grades));
        } else if (newIdStudent > actual.getIdStudent()) {
            actual.setRight(insertRec(actual.getRight(), newIdStudent,grades));
        }

        return actual;
    }

    
    // SEARCH
    public boolean findNode(int idStudent) {
        return searchRec(root, idStudent);
    }

    private boolean searchRec(SubjectNode actual, int wantedIdStudent) {

        if (actual == null) {
            return false;
        }

        if (actual.getIdStudent() == wantedIdStudent) {
            return true;
        }

        if (wantedIdStudent < actual.getIdStudent()) {
            return searchRec(actual.getLeft(), wantedIdStudent);
        } else {
            return searchRec(actual.getRight(), wantedIdStudent);
        }
    }

    
    // DELETE
    public int deleteNode(int idStudent) {
        root = deleteRec(root, idStudent);
        return idStudent;
    }

    private SubjectNode deleteRec(SubjectNode actual, int idStudentToDlt) {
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
        			SubjectNode lowerNode = getLowerNode(actual.getRight());
        			actual.setIdStudent(lowerNode.getIdStudent());
        			actual.setGrades(lowerNode.getGrades());
        			actual.setRight(deleteRec(actual.getRight(), lowerNode.getIdStudent()));
        	}
        }

        return actual;
    }

    // GET THE LOWER ID STUDENT FROM THE RIGHT SUBTREE
    private SubjectNode getLowerNode(SubjectNode rightSubTree) {
        while (rightSubTree.getLeft() != null) {
            rightSubTree = rightSubTree.getLeft();
        }
        return rightSubTree;
    }
    
    public void inOrder(SubjectNode node) {
    	if(node != null) {
    		inOrder(node.getLeft());
    		IO.print("ID: " + node.getIdStudent() + " | NOTAS: ");
    		for (int i = 0; i < node.getGrades().length; i++) {
    		    IO.print(node.getGrades()[i] + " ");
    		}
    		IO.println();
    		inOrder(node.getRight());
    	}
    }
}
