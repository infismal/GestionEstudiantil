package DataAccess;

import java.util.Arrays;
public class GradesDTO {

    private int idStudent;

    private float[] gradesOfMate;
    private float[] gradesOfPhysic;
    private float[] gradesOfAlgebra;
    private float[] gradesOfQuimic;

    public GradesDTO() {
    }

    public GradesDTO(int idStudent, float[] gradesOfMate, float[] gradesOfPhysic,
                     float[] gradesOfAlgebra, float[] gradesOfQuimic) {
        this.idStudent = idStudent;
        this.gradesOfMate = gradesOfMate;
        this.gradesOfPhysic = gradesOfPhysic;
        this.gradesOfAlgebra = gradesOfAlgebra;
        this.gradesOfQuimic = gradesOfQuimic;
    }

    public int getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(int idStudent) {
        this.idStudent = idStudent;
    }

    public float[] getGradesOfMate() {
        return gradesOfMate;
    }

    public void setGradesOfMate(float[] gradesOfMate) {
        this.gradesOfMate = gradesOfMate;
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
        + "\n GradesOfMate     : " + Arrays.toString(getGradesOfMate())
        + "\n GradesOfPhysic   : " + Arrays.toString(getGradesOfPhysic())
        + "\n GradesOfAlgebra  : " + Arrays.toString(getGradesOfAlgebra())
        + "\n GradesOfQuimic   : " + Arrays.toString(getGradesOfQuimic());
    }
}