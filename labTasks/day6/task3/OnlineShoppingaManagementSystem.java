package day6;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class OnlineShoppingaManagementSystem {

	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("day6/application-context.xml");
		Product p = context.getBean("Product",Product.class);
		
		Supplier s =context.getBean("Supplier",Supplier.class);
		
		ShoppingStore sh = context.getBean("ShoppingStore",ShoppingStore.class);
		
		p.displayPoductDetails();
		System.out.println("");
		s.displaySupplierDetails();
		System.out.println("");
		sh.displayShoppingStoreDetails();
		
		
	}
}
