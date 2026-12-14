package dec142DArray;

import java.util.Scanner;

public class ArrayEOCount {
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		ArrayEOCount a=new ArrayEOCount();
		
		int arr[]=new int[5];
		int b[]=new int[arr.length];
		a.acceptArray(arr);
		
		a.Count(arr);
		a.copy(arr, b);
		int c[]=a.returncopy(arr,b);
		a.display(c);
		
		a.leftArray(arr,3);
		
	}
	
	public void acceptArray(int arr[]) {
		System.out.println("Enter array elements");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
	}
	public void Count(int arr[]) {
		int evencount=0,oddcount=0;
		for(int i=0;i<arr.length;i++) {
			if (arr[i]%2==0) {
				evencount++;
		}
			else {
				oddcount++;
			}
		}
		System.out.println("evencount is: "+evencount);
		System.out.println("evencount is: "+oddcount);
		System.out.println();
	}
	
	public void copy(int arr[],int b[]) {
		for(int i=0;i<arr.length;i++) {
			b[i]=arr[i];
		}
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		}
	public int[] returncopy(int arr[],int b[]) {
		for(int i=0;i<arr.length;i++) {
			b[i]=arr[i];
		}
		
			return b;
		
	}
	
	public void leftArray(int arr[],int pos) {
		for(int i=pos;i<arr.length;i++){
			System.out.println(arr[i]);
		}
	}
	
//	public void rightArray(int arr[]) {
//		
//	}
	
	public void display(int arr[]) {
		System.out.println("array elements are");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		System.out.println();
	}
	

}
