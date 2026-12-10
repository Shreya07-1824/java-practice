package dec10ArrayPractical;

import java.util.Scanner;

public class CountEvenMain {
	public static void main(String[] args) {
		CountEven c=new CountEven();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int arr[]=new int[size];
		c.acceptValue(arr);
		c.even(arr);
		
		
	}

}
