package dec11HOmewoekTask;

import java.util.Scanner;

public class Employee {
	private int empid;
	private String empName;
	private double salary;
	private int age;
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}

	public static Scanner sc=new Scanner(System.in);
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public Employee(int empid, String empName, double salary) {
		
		this.empid = empid;
		this.empName = empName;
		this.salary = salary;
	}
	public Employee() {
	      
		
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void acceptEmp(Employee arr[]) {
		for(int i=0;i<arr.length;i++) {
			arr[i]=new Employee();
			arr[i].acceptEmployeeData();
			arr[i].Display();
		}
	}
	
	
	public void acceptEmployeeData() {
		System.out.println("Enter Employee ID");
		setEmpid(sc.nextInt());
		System.out.println("Enter the Employee Name");
		setEmpName(sc.next());
		System.out.println("Enter the Employee Salary");
		setSalary(sc.nextDouble());
		System.out.println("Enter Age");
		setAge(sc.nextInt());
		
	}
	
   public void Display() {
	   System.out.println("Id:"+getEmpid());
	   System.out.println("Name:"+getEmpName());
	   System.out.println("Salary:"+getSalary());
	   System.out.println("Age:"+getAge());
   }
   
   public void SortAsc(Employee arr[]) {
	   for(int i=0;i<arr.length;i++) {
		   for(int j=i+1;j<arr.length;j++) {
			   if(arr[i].getSalary()>arr[j].getSalary()) {
				   Employee e=arr[i];
				   arr[i]=arr[j];
				   arr[j]=e;
			   }
			   
			   
		   }
	   }
   }
   
   public void SortDesc(Employee arr[]) {
	   
	   for(int i=0;i<arr.length;i++) {
		   for(int j=i+1;j<arr.length;j++) {
			   if(arr[i].getAge()>arr[j].getAge()) {
				   Employee e=arr[i];
				   arr[i]=arr[j];
				   arr[j]=e;
			   }
			   
			   
		   }
	   }
   }

}
