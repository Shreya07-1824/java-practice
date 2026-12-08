package dec8constructor;

import java.util.Scanner;

public class Student {
	private String name;
	
	public Student() {
		acceptdetails();
		Display();
		
	}
	public Student(String name) {
		
		setName(name);
		Display();
		
	}
	public void setName(String sname) {
		name=sname;
	}
	public String getName() {
		return name;
	}
	public void acceptdetails() {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter name");
		setName(sc.next());
		
	}
	public void Display() {
		System.out.println("the name is:"+getName());
	}
	
	
	

}
