package day4;

import java.util.List;

public class StudentManagemantSystem {
	
	Integer studentId;
	String studentName;
	List<String> courses;
	
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public void setCourses(List<String> courses) {
		this.courses = courses;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("=========================Task1=================================");
		System.out.println("std id: "+this.studentId);
		System.out.println("std name:"+this.studentName);
		System.out.println("std courses: "+this.courses);
	}
	
}
