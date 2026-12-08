package day5;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class SMS {

	int studentId;
	String studentName ;
	Set<String> subjects ;
	List<String> skills;
	Map<String, Integer> subjectMarks ;
	String[] hobbies;
	
	public SMS(int studentId,String studentName) {
		this.studentId = studentId;
		this.studentName = studentName;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public void setSubjects(Set<String> subjects) {
		this.subjects = subjects;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public void setSubjectMarks(Map<String, Integer> subjectMarks) {
		this.subjectMarks = subjectMarks;
	}

	public void setHobbies(String[] hobbies) {
		this.hobbies = hobbies;
	}

	public void displayStudentDetails() {
		// TODO Auto-generated method stub
		System.out.println("Sid : "+this.studentId);
		System.out.println("Sname :"+this.studentName);
		System.out.println("Subjects:"+this.subjectMarks);
		System.out.println("SKills:"+this.skills);
		System.out.println("Marks:"+this.subjectMarks);
		System.out.println("hobbies:"+this.hobbies);
	}
	
}
