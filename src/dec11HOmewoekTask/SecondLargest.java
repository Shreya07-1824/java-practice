package dec11HOmewoekTask;

import java.util.Scanner;

public class SecondLargest {
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		SecondLargest s=new SecondLargest();
		int arr[]=new int[5];
		s.acceptArray(arr);
		s.SecondLargestArray(arr);
		
		
	}

	
	public void acceptArray(int arr[]) {
		System.out.println("Enter the array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
	}

	
	public void SecondLargestArray(int arr[]) {
		int largest=arr[0];
		int secondlargest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if (arr[i]>largest) {
				secondlargest=largest;
				largest=arr[i];
				
			}
			if(arr[i]>secondlargest && arr[i]!=largest) {
				secondlargest=arr[i];
			}
		}
		System.out.println("second largest element in array is:  "+secondlargest);
	}
}
