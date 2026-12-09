package day6.task2;

public class Doctor {

	int doctorId;
	String doctorName ;
	String specialization; 
	double consultationFee;
	
	public Doctor(int doctorId, String doctorName, String specialization, double consultationFee) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.consultationFee = consultationFee;
	}

	public void setDoctorId(int doctorId) {
		this.doctorId = doctorId;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public void setConsultationFee(double consultationFee) {
		this.consultationFee = consultationFee;
	}

	public int getDoctorId() {
		return doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public String getSpecialization() {
		return specialization;
	}

	public double getConsultationFee() {
		return consultationFee;
	}

	@Override
	public String toString() {
		return "Doctor [doctorId=" + doctorId + ", doctorName=" + doctorName + ", specialization=" + specialization
				+ ", consultationFee=" + consultationFee + "]";
	}
	
	
}

