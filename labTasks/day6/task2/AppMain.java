package day6.task2;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("day6/task2/application-context.xml");
		Hospital d =context.getBean("Hospital",Hospital.class);
		System.out.println(d.getDoctorDetails());
		System.out.println(d);
		
	}

}
