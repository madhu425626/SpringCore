package day2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ac =new ClassPathXmlApplicationContext("day2/application-context.xml");
		Employee emp = ac.getBean("employee",Employee.class);
		emp.displayEmployeeDetails();
	}

}
