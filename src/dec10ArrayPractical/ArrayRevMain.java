package dec10ArrayPractical;

import java.util.Scanner;

public class ArrayRevMain {
	public static void main(String[] args) {
		
	
	ArrayRev a=new ArrayRev();
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the size of array");
	int size = sc.nextInt();
	int arr[]=new int[size];
	
	a.acceptValue(arr);
	a.revarray(arr);
	
	}
}
