package day6;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class ShoppingStore {

	String storeName;
	List<Product> products;
	Set<String> paymentMethods;
	Map<String, Supplier> supplierDetails;
	
	
	
	public ShoppingStore(String storeName, List<Product> products, Set<String> paymentMethods,
			Map<String, Supplier> supplierDetails) {
		super();
		this.storeName = storeName;
		this.products = products;
		this.paymentMethods = paymentMethods;
		this.supplierDetails = supplierDetails;
	}


	public void displayShoppingStoreDetails() {
		// TODO Auto-generated method stub
		System.out.println("=======displayShoppingStoreDetails=========");
		System.out.println("store name:"+this.storeName);
		System.out.println("shopping products:"+this.products);
		System.out.println("shopping paymentmetods:"+this.paymentMethods);
		System.out.println("shopping details:"+this.supplierDetails);
		
	}
	
	
}

