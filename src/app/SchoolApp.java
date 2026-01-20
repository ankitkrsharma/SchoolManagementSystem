package app;

import repository.SchoolRepository; 
import utils.printFunctions;

public class SchoolApp {
	static {
		System.out.println("Program starting......");
	}

	public static void main(String[] args) {
		SchoolRepository repository = new SchoolRepository();
		repository.addCourse(23,"english",1);
		repository.addCourse(25,"Maths",3);
		
		repository.addStudent(1,"Ankit",45,9,repository.getAllCourses().get(0),3000,20);
		repository.addStudent(1,"Sonal",45,8,repository.getAllCourses().get(1),3000);
		utils.printFunctions.listPrint(repository.getAllCourses());
		utils.printFunctions.listPrint(repository.getAllStudents());
	
	}

}