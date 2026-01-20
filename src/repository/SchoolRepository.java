package repository;

import java.util.ArrayList;

import model.user.Course;
import model.user.Student;
import model.user.StudentWithoutScholarship;
import model.user.StudentWithScholarship;
import model.user.Teacher;

public class SchoolRepository {
	private ArrayList<Student> students=new ArrayList<Student>();
	private ArrayList<Teacher> teachers=new ArrayList<Teacher>();
	private ArrayList<Course> courses=new ArrayList<Course>();

	public void addCourse(int courseId, String name, int duration) {
		Course course = new Course(courseId, name, duration);
		courses.add(course);
	}

	public void addStudent(int id, String name, int rollNo, int grade, Course course, int fees) {
		Student student = new StudentWithoutScholarship(id, name, rollNo, grade, course, fees);
		students.add(student);
	}

	public void addStudent(int id, String name, int rollNo, int grade, Course course, int fees,
			int scholarshipPercentage) {
		Student student = new StudentWithScholarship(id, name, rollNo, grade, course, fees, scholarshipPercentage);
		students.add(student);
	}

	public ArrayList<Student> getAllStudents() {
		return students;

	}
	public ArrayList<Course> getAllCourses() {
		return courses;

	}}


