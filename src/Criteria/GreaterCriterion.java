package Criteria;

import BusinessLogic.StudentClass;
// import DataAccess.StudentDTO;

public class GreaterCriterion implements Criterion {

	private Integer referenceValue;
	
	public GreaterCriterion(Integer referenceValue) {
		
		this.referenceValue = referenceValue;
	}
	
	
	@Override
	public boolean conditionIsSatisfied(StudentClass myStudent) {
		
		return myStudent.getIdCard().compareTo(referenceValue) > 0;
	}
	
}
