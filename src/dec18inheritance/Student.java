package dec18inheritance;

import java.util.Scanner;

public class Student extends Person{
	private String course;
	
	Scanner sc= new Scanner(System.in);
	
	public Student() {
		
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	
	
	public void acceptStudent() {
		acceptPerson();
		System.out.println("Enter student name");
		setCourse(sc.next());
		
	}
	
	public void showStudent() {
		showPerson();
		System.out.println("name of person is :"+getCourse());
		
	}

}
