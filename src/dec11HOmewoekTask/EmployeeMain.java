package dec11HOmewoekTask;

import java.util.Scanner;

public class EmployeeMain {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		Employee e=new Employee();
		Employee arr[]=new Employee[2];
		
		e.acceptEmp(arr);
		e.SortAsc(arr);
		
		System.out.println("Employees in ascending order of Salary");
		for(int i=0;i<arr.length;i++) {
		arr[i].Display();
		}
		
		e.SortDesc(arr);
		
		System.out.println("Employees in decending order of Age");
		for(int i=0;i<arr.length;i++) {
		arr[i].Display();
		}
		
	}

}
