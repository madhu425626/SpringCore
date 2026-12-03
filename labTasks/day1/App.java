//concept setter injection

/*	what i have learnt inthis  task
	->use correct and simple and meaning full field and class names
	->pass another been id as a ref if is expecting custum type as shown in below  employee is expectig department type
	->while creating ClassPathXmlApplicationContext("Pass ralative path of appication-context including package") 
	-> in bean pass complete package name of class in "." indication as class name and unique id
	-> give all the name of fields and value as values.
	-> if property is expecting the pass ref=""
	-> get the id in app.java with passing id and .class in getBean(id,.class) 
*/
package day1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method hello spring");

//		ApplicationContext context = new ClassPathXmlApplicationContext("day1/application-context.xml"); //starts ioc container raeds xml file from class path
//		FirstProgramme bean = context.getBean("program01",FirstProgramme.class);
//		bean.m1();
//		
//		System.out.println();
//		
//		ApplicationContext context1 = new ClassPathXmlApplicationContext("day1/application-context.xml");
//		Emp emp = context1.getBean("program02",Emp.class);	//mention  of class we want to execute
//		emp.sal();

//-------------------------------student task1--------------------------------		
		/*
		 * ApplicationContext con = new
		 * ClassPathXmlApplicationContext("day1/application-context.xml");//mension path
		 * of app contaxt IOC will go there Student s1 =
		 * con.getBean("program03",Student.class); //id and classtype cast //
		 * s1.setStudentId(101); // s1.setStudentName("rama"); // s1.setCourse("java");
		 * // s1.setFees(15000); System.out.println(s1.getStudentId());
		 * System.out.println(s1.getStudentName()); System.out.println(s1.getCourse());
		 * System.out.println(s1.getFees());
		 */

//-------------------------------department and employee task2-------------------------------

/*		
		  //telling the ioc containter to go to app-context for bean
    		  ApplicationContext department = new ClassPathXmlApplicationContext("day1/application-context.xml"); 
    		  			//		id and class type
    		  Department d = department.getBean("department",Department.class); // returs object of department class
    		  System.out.println(d.getDepartmentId());
    		 System.out.println(d.getDepartmentName()); 
    		 d.setDepartmentId(501);
    		 d.setDepartmentName("IT");
    		 System.out.println(d.getDepartmentId());
    		 System.out.println(d.getDepartmentName()); 
		 
*/
		
		//---------------------------------emp task--------------------------------
		
		ApplicationContext cpx1 = new ClassPathXmlApplicationContext("day1/application-context.xml");
		Department d = cpx1.getBean("department",Department.class);
		
		
		ApplicationContext cpx = new ClassPathXmlApplicationContext("day1/application-context.xml");
		//id and  type				id same as in the path
		Employee e = cpx.getBean("employee",Employee.class);
		
		e.setEmployeeId(1001);
		e.setEmployeeName("Ravi");
		e.setSalary(35000);
		d.setDepartmentId(501);
		d.setDepartmentName("IT");
		
		
		
		System.out.println(e.getEmployeeId());;
		System.out.println(e.getEmployeeName());
		System.out.println(e.getSalary());
		System.out.println(d.getDepartmentId());
		System.out.println(d.getDepartmentName());
	}
}
