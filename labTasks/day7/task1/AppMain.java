//Concepts: XML Configuration, init-method, destroy-method, Constructor, Setter Injection and Bean Life Cycle.
package day7.task1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("day7/task1/application-context.xml");
		MusicPlayerApplication mpa=context.getBean("MusicPlayerApplication",MusicPlayerApplication.class);
		mpa.playSong();
		context.close();
	}

}
