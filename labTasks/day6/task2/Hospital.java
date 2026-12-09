package day6.task2;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Hospital {

	String hospitalName;
	List<String> departments;
	Set<String> facilities;
	Map<Integer, Doctor> doctorDetails;
	
	public Hospital(String hospitalName, List<String> departments, Set<String> facilities,
			Map<Integer, Doctor> doctorDetails) {
		super();
		this.hospitalName = hospitalName;
		this.departments = departments;
		this.facilities = facilities;
		this.doctorDetails = doctorDetails;
	}

	public String getHospitalName() {
		return hospitalName;
	}

	public List<String> getDepartments() {
		return departments;
	}

	public Set<String> getFacilities() {
		return facilities;
	}

	public Map<Integer, Doctor> getDoctorDetails() {
		return doctorDetails;
	}

	@Override
	public String toString() {
		return "Hospital [hospitalName=" + hospitalName + ", departments=" + departments + ", facilities=" + facilities
				+ ", doctorDetails=" + doctorDetails + "]";
	}
	
	
}
