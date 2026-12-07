package day4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context = new ClassPathXmlApplicationContext("day4/application-contect.xml");
		StudentManagemantSystem sms = context.getBean("StudentManagemantSystem",StudentManagemantSystem.class);
		sms.displayStudentDetails();
		
		EmployeeSkill e =context.getBean("EmployeeSkill",EmployeeSkill.class);
		e.displayEmployeeDetails();
		
		OnlineShoppingManagement onlineShopping = context.getBean("OnlineShoppingManagement",OnlineShoppingManagement.class);
		onlineShopping.displayCoutomerDetails();

	}

}
