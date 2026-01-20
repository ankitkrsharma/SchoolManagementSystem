package model.user;

public class StudentWithoutScholarship extends Student {
	public StudentWithoutScholarship(int id, String name, int rollNo, int grade, Course course, int fees) {
		super(id, name, rollNo, grade, course, fees);
		
		
	}

	@Override
	public String getDetails() {
		
		return "hello2";//implement it later
	}

	@Override
	public int calculateFees() {
		
		return getFees();
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "  ID: "+this.getId()+ "  Name: "+ this.getName()+" Roll No: "+ this.getRole()+"  Grade: "+this.getGrade()+"  Course: "+this.getCourse().getDetails()+"  Fees: "+this.getFees();
	}
	

}
