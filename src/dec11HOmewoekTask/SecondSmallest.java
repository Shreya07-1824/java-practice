package dec11HOmewoekTask;

import java.util.Scanner;

public class SecondSmallest {
	static Scanner sc =new Scanner(System.in);
	public static void main(String[] args) {
		
		SecondSmallest s=new SecondSmallest();
		System.out.println("enter the size of array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		s.acceptArray(arr);
		s.secondSmallest(arr);
		
		
	}
	
	
	public void acceptArray(int arr[]) {
		System.out.println("Enter the array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
	}
	
	public void secondSmallest(int arr[]) {
		int smallest=arr[0];
		int secondsmallest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if (arr[i]<smallest) {
				secondsmallest=smallest;
				smallest=arr[i];
			}
			if (arr[i]<secondsmallest || smallest==secondsmallest && arr[i]!=smallest) {
				secondsmallest=arr[i];
			}
		}
		System.out.println("the second smallest element is: "+secondsmallest);
	}

}
