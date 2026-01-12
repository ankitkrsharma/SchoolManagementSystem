package model.user;

public class tempararyTeacher extends Teacher {
	private int numberOfDaysWorked;
	private int perDayWage;

	public int getNumberOfDaysWorked() {
		return numberOfDaysWorked;
	}

	public void setNumberOfDaysWorked(int numberOfDaysWorked) {
		this.numberOfDaysWorked = numberOfDaysWorked;
	}
	public int calculateSalary() {
		return numberOfDaysWorked*perDayWage;
		
	}
	

	public int getPerDayWage() {
		return perDayWage;
	}

	public void setPerDayWage(int perDayWage) {
		this.perDayWage = perDayWage;
	}
	
}
