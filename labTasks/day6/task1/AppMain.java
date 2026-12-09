package day6.task1;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;


public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context =new ClassPathXmlApplicationContext("day6/task1/application-context.xml");
		College aivnanash =context.getBean("College",College.class);
		System.out.println(aivnanash);
	}

}
