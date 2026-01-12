package model.user;

public class StudentWithScholarship extends Student {
	private int scholarshipPercentage;

	public int calculateFees() {
		int fees = getFees();
		return fees - (fees * scholarshipPercentage) / 100;
	}

	public String getDetails() {
		return "hello";
	}

	public int getScholarshipPercentage() {
		return scholarshipPercentage;
	}

	public void setScholarshipPercentage(int scholarshipPercentage) {
		if (scholarshipPercentage > 1 && scholarshipPercentage < 100)
			this.scholarshipPercentage = scholarshipPercentage;
	}

}
