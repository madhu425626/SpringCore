package day6;

public class Product {
	
	int productId;
	String productName;
	double price;
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", price=" + price + "]";
	}
	public void displayPoductDetails() {
		System.out.println("=======displayPoductDetails=========");

		System.out.println("p id:"+this.productId);
		System.out.println("p name:"+this.productName);
		System.out.println("p price: "+this.price);
	}
	
	
	
}
