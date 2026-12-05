package day3;

public class Student {

	private String name;
	private int rollNum;
	private double math;
	private double science;
	private double eng;
	private double phy;
	private double telugu;
	private double avgMarks;
	private char	 grade;
	private Address address;
	
	public double getMath() {
		return math;
	}

	public void setMath(double math) {
		this.math = math;
	}

	public double getScience() {
		return science;
	}

	public void setScience(double science) {
		this.science = science;
	}

	public double getEng() {
		return eng;
	}

	public void setEng(double eng) {
		this.eng = eng;
	}

	public double getPhy() {
		return phy;
	}

	public void setPhy(double phy) {
		this.phy = phy;
	}

	public double getTelugu() {
		return telugu;
	}

	public void setTelugu(double telugu) {
		this.telugu = telugu;
	}
	
	public double findTotal()
	{
		
		return this.getMath()+this.getScience()+this.getPhy()+this.getEng()+this.getTelugu();
	}
	
	public double findAverage()
	{
		double avg;
		avg = (this.getMath()+this.getScience()+this.getPhy()+this.getEng()+this.getTelugu())/5;
		return avg;
	}
	
	public char findGrade()
	{
		if(findAverage() <= 100.0 && findAverage()>=90.0)
		{
			return 'A';
		}
		else if(findAverage() <= 89.0 && findAverage()>=70.0)
		{
			return 'B';
		}else if(findAverage() <= 69.0 && findAverage()>=60.0)
		{
			return 'C';
		}
		return 'f';
	}
	
	public void printDetail()
	{
		System.out.println("=======================Student Report=======================");
		System.out.println("Student Name: "+this.getName());
		System.out.println("Student RollNum: "+this.getRollNum());
		System.out.println("Student MathMarks: "+this.getMath());
		System.out.println("Student ScienceMarks: "+this.getScience());
		System.out.println("Student EnglishMarks: "+this.getEng());
		System.out.println("Student PhysicsMarks: "+this.getPhy());
		System.out.println("Student TeluguMarks: "+this.getTelugu());
		System.out.println("Student total 5 sub Average :"+this.findAverage());
		System.out.println("Student total Marks :"+this.findTotal());
		System.out.println("Student Grade :"+this.findGrade());
		address.displayDetails();
	
	}
	
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public int getRollNum() {
		return rollNum;
	}
	public void setRollNum(int rollNum) {
		this.rollNum = rollNum;
	}
	
	public double getAvgMarks() {
		return avgMarks;
	}
	public void setAvgMarks(double avgMarks) {
		this.avgMarks = avgMarks;
	}
	public char getGrade() {
		return grade;
	}
	public void setGrade(char grade) {
		this.grade = grade;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNum=" + rollNum + ", avgMarks="
				+ avgMarks + ", grade=" + grade + "]";
	}
	
	
	
}
