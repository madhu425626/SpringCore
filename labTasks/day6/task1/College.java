package day6.task1;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class College {

	 String collegeName;
	 List<String> studentNames ;
	 Set<String> courses;
	 Map<String, Faculty> facultyDetails;
	 public String getCollegeName() {
		 return collegeName;
	 }
	 public void setCollegeName(String collegeName) {
		 this.collegeName = collegeName;
	 }
	 public List<String> getStudentNames() {
		 return studentNames;
	 }
	 public void setStudentNames(List<String> studentNames) {
		 this.studentNames = studentNames;
	 }
	 public Set<String> getCourses() {
		 return courses;
	 }
	 public void setCourses(Set<String> courses) {
		 this.courses = courses;
	 }
	 public Map<String, Faculty> getFacultyDetails() {
		 return facultyDetails;
	 }
	 public void setFacultyDetails(Map<String, Faculty> facultyDetails) {
		 this.facultyDetails = facultyDetails;
	 }
	 @Override
	 public String toString() {
		return "College [collegeName=" + collegeName + ", studentNames=" + studentNames + ", courses=" + courses
				+ ", facultyDetails=" + facultyDetails + "]";
	 }
	 
	 
}
