package Criteria;

import BusinessLogic.StudentClass;
// import DataAccess.StudentDTO;

public class EqualOrLessCriterion implements Criterion {

	private Integer referenceValue;
	
	public EqualOrLessCriterion(Integer referenceValue) {
		
		this.referenceValue = referenceValue;
	}
	
	@Override
	public boolean conditionIsSatisfied(StudentClass myStudent) {
		
		return myStudent.getIdCard().equals(referenceValue) || myStudent.getIdCard().compareTo(referenceValue) < 0;
	}

}
