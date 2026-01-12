package model.user;

public class permanentTeacher extends Teacher {
	private int salary;

	public void setSalary(int salary) {
		this.salary=salary;
		
	}
	public int getSalary() {
		return salary;
	}
	
	public int calculateSalary() {
		return salary-getDeductions();
	}
	
	

}
