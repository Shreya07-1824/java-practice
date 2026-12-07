package dec3Practical;

import java.nio.charset.IllegalCharsetNameException;
import java.util.Scanner;

public class Student {
	private int  id;
	private String name;
	private int age;
	
	
	public void  setId(int sid) {
		id=sid;
		
	}
	public int getId() {
		return id;
	}
	
	public void setName(String sname) {
		name=sname;
		
	}
	public String getName() {
		return name;
	}
	
	public void setAge(int sage) {
		age=sage;
		
	}
	public int getAge() {
		return age;
	}
	public void acceptdetails(Scanner sc) {
		System.out.println("Enter student id");
		setId(sc.nextInt());
		
		System.out.println("Enter name:");
		setName(sc.next());
		
		System.out.println("Enter student age:");
		setAge(sc.nextInt());
		
	}
	
	public void display() {
		System.out.println("Id is:"+getId());
		System.out.println("Name is:"+getName());
		System.out.println("Age is:"+getAge());
	}
	

	
public static void main(String[] args) {
	Student s=new Student();
	Scanner sc =new Scanner(System.in);
	s.acceptdetails(sc);
	s.display();
}

	

}
