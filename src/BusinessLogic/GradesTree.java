package BusinessLogic;

import DataAccess.GradesDTO;
import DataAccess.GradesDAO;
public class GradesTree {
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

	
    public GradesTree() {
        root = null;
        dao = new GradesDAO();
        }

    //CHECK IF THE STUDENT TREE IS EMPTY
    public boolean isEmpty() {
    	return root == null;
    }
    
    
    // INSERT NODE FROM USER
    public int insertNodeFromUser(GradesDTO grades) throws Exception {
    		root = insertRec(root,grades.getIdStudent(), grades.getGradesOfMate(), grades.getGradesOfPhysic(),
    				grades.getGradesOfAlgebra(),grades.getGradesOfQuimic());
    		dao.create(grades);
       	return grades.getIdStudent();
    }
    //INSERT NODE FROM DB
    public int insertNodeFromDB(GradesDTO grades) throws Exception {
		root = insertRec(root,grades.getIdStudent(), grades.getGradesOfMate(), grades.getGradesOfPhysic(),
				grades.getGradesOfAlgebra(),grades.getGradesOfQuimic());
   	return grades.getIdStudent();
}
// cambiado para usar private en variables
    private SubjectNode insertRec(SubjectNode actual, int newIdStudent, float[] gradesMath,
    		float[] gradesPhysic, float[] gradesAlgebra, float[] gradesQuimic) {

        if (actual == null) {
            return new SubjectNode(newIdStudent,gradesMath,gradesPhysic,gradesAlgebra,gradesQuimic);
        }

        if (newIdStudent < actual.getIdStudent()) {
            actual.setLeft(insertRec(actual.getLeft(), newIdStudent,gradesMath,gradesPhysic,gradesAlgebra,gradesQuimic));
        } else if (newIdStudent > actual.getIdStudent()) {
            actual.setRight(insertRec(actual.getRight(), newIdStudent,gradesMath,gradesPhysic,gradesAlgebra,gradesQuimic));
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
    private SubjectNode getLowerNode(SubjectNode rightSubTree) {
        while (rightSubTree.getLeft() != null) {
            rightSubTree = rightSubTree.getLeft();
        }
        return rightSubTree;
    }
    
    public void inOrder(SubjectNode node) {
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
    		IO.print("Algebra: ");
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
}
