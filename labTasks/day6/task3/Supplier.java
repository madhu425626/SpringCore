package day6;

public class Supplier {
	
	int supplierId;
	String supplierName;
	String location;
	
	
	public void setSupplierId(int supplierId) {
		this.supplierId = supplierId;
	}


	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public Supplier() {
		super();
	}


	public int getSupplierId() {
		return supplierId;
	}


	public String getSupplierName() {
		return supplierName;
	}


	public String getLocation() {
		return location;
	}


	@Override
	public String toString() {
		return "Supplier [supplierId=" + supplierId + ", supplierName=" + supplierName + ", location=" + location + "]";
	}


	public void displaySupplierDetails() {
		// TODO Auto-generated method stub
		System.out.println("=======displaySupplierDetails=========");

		System.out.println("supplier id :"+this.supplierId);
		System.out.println("supplier name :"+this.supplierName);
		System.out.println("supplier location :"+this.location);
	}
	
	
	
	
}
