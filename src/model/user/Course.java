package model.user;

public class Course {
	private int courseId;
	private String name;
	private int duration;

	public Course(int courseId,String name, int duration) {
		this.courseId=courseId;
		this.name = name;
		this.duration = duration;

	}

	public String getDetails() {
		return "  Id: "+courseId+"  Name: " + name + "  Duration: " + duration;
	}

	public int getCourseId() {
		return courseId;
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.getDetails();
	}

	
}
