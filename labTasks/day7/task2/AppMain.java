package day7.task2;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext cp = new  ClassPathXmlApplicationContext("day7/task2/application-context.xml");
		PrinterApplication pa =cp.getBean("PrinterApplication",PrinterApplication.class);
		pa.printDocument();
		cp.close();
	}

}
