package day2;

public class Employee {

	int employeeId;
	String employeeName;
	double salary;
	String department;
	public Employee(int employeeId, String employeeName, double salary, String department) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.salary = salary;
		this.department = department;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ",\n employeeName=" + employeeName + ",\n salary=" + salary
				+ ",\n department=" + department + "]";
	}
	
	public void displayEmployeeDetails()
	{
		System.out.println(this.toString());
	}
}
