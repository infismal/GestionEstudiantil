package DataAccess;

import java.util.Arrays;
import BusinessLogic.StudentClass;
public class GradesDTO {

    private int idStudent;

    private float[] gradesOfMath;
    private float[] gradesOfPhysic;
    private float[] gradesOfAlgebra;
    private float[] gradesOfQuimic;

    public GradesDTO() {
    }

    public GradesDTO(StudentClass sc) throws Exception {
    	validateGrades(sc.getGradesOfMath());
    	validateGrades(sc.getGradesOfPhysic());
    	validateGrades(sc.getGradesOfAlgebra());
    	validateGrades(sc.getGradesOfQuimic());
        this.idStudent = sc.getIdStudent();
        this.gradesOfMath = sc.getGradesOfMath();
        this.gradesOfPhysic = sc.getGradesOfPhysic();
        this.gradesOfAlgebra = sc.getGradesOfAlgebra();
        this.gradesOfQuimic = sc.getGradesOfQuimic();
    }
    private void validateGrades(float[] grades) throws Exception {
        if (grades == null || grades.length != 5) {
            throw new IllegalArgumentException("Las notas deben tener exactamente 5 valores.");
        }

        for (float grade : grades) {
            if (grade < 0 || grade > 10) {
                throw new IllegalArgumentException("Las notas deben estar entre 0 y 10.");
            }
        }
    }
    public int getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(int idStudent) {
        this.idStudent = idStudent;
    }

    public float[] getGradesOfMath() {
        return gradesOfMath;
    }

    public void setGradesOfMath(float[] gradesOfMate) {
        this.gradesOfMath = gradesOfMate;
    }

    public float[] getGradesOfPhysic() {
        return gradesOfPhysic;
    }

    public void setGradesOfPhysic(float[] gradesOfPhysic) {
        this.gradesOfPhysic = gradesOfPhysic;
    }

    public float[] getGradesOfAlgebra() {
        return gradesOfAlgebra;
    }

    public void setGradesOfAlgebra(float[] gradesOfAlgebra) {
        this.gradesOfAlgebra = gradesOfAlgebra;
    }

    public float[] getGradesOfQuimic() {
        return gradesOfQuimic;
    }

    public void setGradesOfQuimic(float[] gradesOfQuimic) {
        this.gradesOfQuimic = gradesOfQuimic;
    }
    
    @Override
    public String toString() {
        return getClass().getName()
        + "\n IdStudent        : " + getIdStudent()
        + "\n GradesOfMate     : " + Arrays.toString(getGradesOfMath())
        + "\n GradesOfPhysic   : " + Arrays.toString(getGradesOfPhysic())
        + "\n GradesOfAlgebra  : " + Arrays.toString(getGradesOfAlgebra())
        + "\n GradesOfQuimic   : " + Arrays.toString(getGradesOfQuimic());
    }
}