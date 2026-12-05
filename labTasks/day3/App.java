package day3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		
		ApplicationContext s= new ClassPathXmlApplicationContext("day3/application-context.xml");		
		Student student =s.getBean("Student",Student.class);
		student.printDetail();
	
		
	}

}
