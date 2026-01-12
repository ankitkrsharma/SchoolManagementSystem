package model.user;

public abstract class Student extends User {
	private int rollNo;
	private int grade;
	private String course;
	private int currentClass;
	private int fees;
	
		
	public abstract String getDetails();
	public abstract int calculateFees();
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public int getGrade() {
		return grade;
	}
	public void setGrade(int grade) {
		this.grade = grade;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getCurrentClass() {
		return currentClass;
	}
	public void setCurrentClass(int currentClass) {
		this.currentClass = currentClass;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	

}
