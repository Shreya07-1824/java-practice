package dec10ArrayPractical;

import java.util.Scanner;

public class PrimeMAin {
	public static void main(String[] args) {
		Prime p= new Prime();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int arr[]=new int[size];
		
		p.acceptValue(arr);
		p.prime(arr);
		
		
	}

}
