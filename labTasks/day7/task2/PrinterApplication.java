package day7.task2;

public class PrinterApplication {

	String printerName;
	String documentName;
	public PrinterApplication(String printerName, String documentName) {
		super();
		this.printerName = printerName;
		this.documentName = documentName;
		
		System.out.println("Object is created");
	}
	public void inIt()
	{
		System.out.println("Printer is Ready");
	}
	
	public void printDocument()
	{
		System.out.println("Printer Name is :"+this.printerName);
		System.out.println("Document Printed!!!");
	}
	
	public void destroy()
	{
		System.out.println("Printer turned off");
	}
}
