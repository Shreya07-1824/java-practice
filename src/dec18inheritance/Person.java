package dec18inheritance;

import java.util.Scanner;

public class Person {
	private String name;
	private int age;
	
	Scanner sc= new Scanner(System.in);
	
	public Person() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public void acceptPerson() {
		System.out.println("Enter person name");
		setName(sc.next());
		System.out.println("Enter person age :");
		setAge(sc.nextInt());
	}
	
	public void showPerson() {
		System.out.println("name of person is :"+getName());
		System.out.println("age of person is :"+getAge());

	}

}
