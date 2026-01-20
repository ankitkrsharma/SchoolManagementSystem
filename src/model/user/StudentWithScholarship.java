package model.user;



public class StudentWithScholarship extends Student {
	private int scholarshipPercentage;

	public StudentWithScholarship(int id, String name, int rollNo, int grade, Course course, int fees,
			int scholarshipPercentage) {
		super(id, name, rollNo, grade, course, fees);
		this.scholarshipPercentage = scholarshipPercentage;
	}


	@Override
	public int calculateFees() {
		int fees = getFees();
		return fees - (fees * scholarshipPercentage) / 100;
	}

	@Override
	public String getDetails() {
		return "hello1";// implement it later
	}

	public int getScholarshipPercentage() {
		return scholarshipPercentage;
	}

	public void setScholarshipPercentage(int scholarshipPercentage) {
		if (scholarshipPercentage > 1 && scholarshipPercentage < 100)
			this.scholarshipPercentage = scholarshipPercentage;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "  ID: "+this.getId()+ "  Name: "+ this.getName()+" Roll No: "+ this.getRole()+"  Grade: "+this.getGrade()+"  Course: "+this.getCourse().getDetails()+"  Fees: "+this.getFees()+"  Fees After Scholarship:  "+this.calculateFees();
	}
	

}
