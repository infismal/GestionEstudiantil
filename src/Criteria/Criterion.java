package Criteria;
// import DataAccess.StudentDTO;
import BusinessLogic.StudentClass;

public  interface Criterion {

	boolean conditionIsSatisfied(StudentClass myStudent);
	
}
