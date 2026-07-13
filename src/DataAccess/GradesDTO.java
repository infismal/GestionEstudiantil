package DataAccess;

import java.util.Arrays;

public class GradesDTO {

    private int idStudent;

    private Double[] gradesOfMath;
    private Double[] gradesOfPhysic;
    private Double[] gradesOfAlgebra;
    private Double[] gradesOfChemistry;

    public GradesDTO() {
    }

    public int getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(int idStudent) {
        this.idStudent = idStudent;
    }

    public Double[] getGradesOfMath() {
        return gradesOfMath;
    }

    public void setGradesOfMath(Double[] gradesOfMath) {
        this.gradesOfMath = gradesOfMath;
    }

    public Double[] getGradesOfPhysic() {
        return gradesOfPhysic;
    }

    public void setGradesOfPhysic(Double[] gradesOfPhysic) {
        this.gradesOfPhysic = gradesOfPhysic;
    }

    public Double[] getGradesOfAlgebra() {
        return gradesOfAlgebra;
    }

    public void setGradesOfAlgebra(Double[] gradesOfAlgebra) {
        this.gradesOfAlgebra = gradesOfAlgebra;
    }

    public Double[] getGradesOfChemistry() {
        return gradesOfChemistry;
    }

    public void setGradesOfChemistry(Double[] gradesOfChemistry) {
        this.gradesOfChemistry = gradesOfChemistry;
    }
    
    @Override
    public String toString() {
        return getClass().getName()
        + "\n IdStudent        : " + getIdStudent()
        + "\n GradesOfMath     : " + Arrays.toString(getGradesOfMath())
        + "\n GradesOfPhysic   : " + Arrays.toString(getGradesOfPhysic())
        + "\n GradesOfAlgebra  : " + Arrays.toString(getGradesOfAlgebra())
        + "\n GradesOfChemistry: " + Arrays.toString(getGradesOfChemistry());
    }
}