package day1;

public class Department {

	private int departmentId;
	private String departmentName;
	@Override
	public String toString() {
		return "Employee [departmentId=" + departmentId + ", departmentName=" + departmentName + "]";
	}
	
	public int getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	
	
}
