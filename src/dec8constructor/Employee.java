package dec8constructor;

import java.util.Scanner;

public class Employee {
	
	private int empid;
	private String name;
	private int age;
	private double salary;
	
	
	public Employee(int empid,String name,int age,double salary) {
		setEmpId(empid);
		setName(name);
		setAge(age);
		setSalary(salary);
		Display();
	}
	
	public void setEmpId(int eid) {
		empid=eid;
	}
	public void setName(String ename) {
		name=ename;
	}
	public void setAge(int sage) {
		age=sage;
	}
	public void setSalary(double esalary) {
		salary=esalary;
	}
	public int getEmpId() {
		return empid;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
		
	}
	public double getSalary() {
		return salary;
	}
	
	public void AcceptDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id:");
		setEmpId(sc.nextInt());
		System.out.println("Enter Name:");
		setName(sc.next());
		System.out.println("Enter Age:");
		setAge(sc.nextInt());
		System.out.println("Enter salary:");
		setSalary(sc.nextDouble());
		
	}
	public void Display() {
		System.out.println("id is:"+getEmpId());
		System.out.println("NAme is:"+getName());
		System.out.println("Age is:"+getAge() );
		System.out.println("Salary is:"+getSalary() );
	}
	

}
