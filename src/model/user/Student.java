package model.user;


public abstract class Student extends User {
	private int rollNo;
	private int grade;
	private Course course;
	private int fees;
	
		
	public Student(int id, String name, int rollNo, int grade, Course course, int fees) {
		super(id, name,"student");
		this.rollNo = rollNo;
		this.grade = grade;
		this.course = course;
		this.fees = fees;
	}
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
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	

}
