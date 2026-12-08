package day5;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("day5/application-context.xml");
		SMS s = context.getBean("SMS",SMS.class); //ID AND CLASS TYPE
		s.displayStudentDetails();
	}

}
