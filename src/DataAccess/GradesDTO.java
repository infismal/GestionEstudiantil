package DataAccess;

import java.util.Arrays;

public class GradesDTO {

    private int idStudent;

    private Float[] gradesOfMath;
    private Float[] gradesOfPhysic;
    private Float[] gradesOfAlgebra;
    private Float[] gradesOfChemistry;

    public GradesDTO() {
    }

    public int getIdStudent() {
        return idStudent;
    }

    public void setIdStudent(int idStudent) {
        this.idStudent = idStudent;
    }

    public Float[] getGradesOfMath() {
        return gradesOfMath;
    }

    public void setGradesOfMath(Float[] gradesOfMath) {
        this.gradesOfMath = gradesOfMath;
    }

    public Float[] getGradesOfPhysic() {
        return gradesOfPhysic;
    }

    public void setGradesOfPhysic(Float[] gradesOfPhysic) {
        this.gradesOfPhysic = gradesOfPhysic;
    }

    public Float[] getGradesOfAlgebra() {
        return gradesOfAlgebra;
    }

    public void setGradesOfAlgebra(Float[] gradesOfAlgebra) {
        this.gradesOfAlgebra = gradesOfAlgebra;
    }

    public Float[] getGradesOfChemistry() {
        return gradesOfChemistry;
    }

    public void setGradesOfChemistry(Float[] gradesOfChemistry) {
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