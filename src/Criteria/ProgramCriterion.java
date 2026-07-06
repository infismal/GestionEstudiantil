package Criteria;

import BusinessLogic.StudentClass;
// import DataAccess.StudentDTO;

public class ProgramCriterion implements Criterion {

	
	private String program;
	
	public ProgramCriterion(String program) {
		
		this.program = program;
	}
	
	
	@Override
	public boolean conditionIsSatisfied(StudentClass myStudent) {
		
		return  myStudent.getCareer().equals(program);
	}
}
