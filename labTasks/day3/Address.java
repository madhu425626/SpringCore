package day3;

public class Address {

	private int houseNum;
	private String street;
	private String city;
	private String state;
	private int pinCode;
	
	public Address(int houseNum, String street, String city, String state, int pinCode) {
		super();
		this.houseNum = houseNum;
		this.street = street;
		this.city = city;
		this.state = state;
		this.pinCode = pinCode;
	}
	

	public int getHouseNum() {
		return houseNum;
	}

	public String getStreet() {
		return street;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public int getPinCode() {
		return pinCode;
	}


	public void displayDetails()
	{
		System.out.println("=======================Student Address=======================");
		System.out.println("City :"+this.getCity());
		System.out.println("HouseNum :"+this.getHouseNum());
		System.out.println("Pincode :"+this.getPinCode());
		System.out.println("State :"+this.getState());
		System.out.println("Street :"+this.getStreet());
	}
	@Override
	public String toString() {
		return "Address [houseNum=" + houseNum + ",\n street=" + street + ",\n city=" + city + ",\n state=" + state
				+ ",\n pinCode=" + pinCode + "]";
	}
	
	
	
	
} 
