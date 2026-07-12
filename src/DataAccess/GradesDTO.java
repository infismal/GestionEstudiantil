package DataAccess;

import java.util.Arrays;
import BusinessLogic.StudentClass;
public class GradesDTO {

    private int idStudent;

    private Float[] gradesOfMath;
    private Float[] gradesOfPhysic;
    private Float[] gradesOfAlgebra;
    private Float[] gradesOfChemistry;

    public GradesDTO() {
    }

    public GradesDTO(StudentClass sc) throws Exception {
    	validateGrades(sc.getGradesOfMath());
    	validateGrades(sc.getGradesOfPhysic());
    	validateGrades(sc.getGradesOfAlgebra());
    	validateGrades(sc.getGradesOfChemistry());
        this.idStudent = sc.getIdStudent();
        this.gradesOfMath = sc.getGradesOfMath();
        this.gradesOfPhysic = sc.getGradesOfPhysic();
        this.gradesOfAlgebra = sc.getGradesOfAlgebra();
        this.gradesOfChemistry = sc.getGradesOfChemistry();
    }
    private void validateGrades(Float[] grades) throws Exception {
        if (grades == null || grades.length != 5) {
            throw new IllegalArgumentException("Las notas deben tener exactamente 5 valores.");
        }

        for (Float grade : grades) {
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