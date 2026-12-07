package day4;

import java.util.Set;

public class EmployeeSkill {
	 Integer employeeId;
	 String employeeName;
	 Set<String> employeeSkills;
	 
	 public void setEmployeeId(Integer employeeId)
	 {
		 this.employeeId = employeeId;
	 }
	 
	 public void setEmployeeName(String employeeName)
	 {
		 this.employeeName = employeeName;
	 }
	 
	 public void setEmployeeSkills(Set<String> employeeSkills)
	 {
		 this.employeeSkills = employeeSkills;
	 }

	 public void displayEmployeeDetails() {
		System.out.println("=========================Task2=================================");
		 System.out.println("employee id:"+this.employeeId);
		 System.out.println("employee Name:"+this.employeeName);
		 System.out.println("employee Skills:"+this.employeeSkills);
		
	 }
}