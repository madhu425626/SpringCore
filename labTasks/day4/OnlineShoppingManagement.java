package day4;

import java.util.List;
import java.util.Set;

public class OnlineShoppingManagement {

	Integer customerId;
	String customerName;
	List<String> products;
	Set<String> paymentMethods;
	
	public OnlineShoppingManagement(Integer customerId, String customerName, List<String> products,
			Set<String> paymentMethods) 
	{
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.products = products;
		this.paymentMethods = paymentMethods;
	}

	public void displayCoutomerDetails() {
		// TODO Auto-generated method stub
		System.out.println("================================Task3========================");
		System.out.println("cid:"+this.customerId);
		System.out.println("cname:"+this.customerName);
		System.out.println("products:"+this.products);
		System.out.println("paymentMethods:"+this.paymentMethods);
	}

	
	
}
