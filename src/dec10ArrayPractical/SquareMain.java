package dec10ArrayPractical;

import java.util.Scanner;

public class SquareMain {
	public static void main(String[] args) {
		Square s=new Square();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int arr[]=new int[size];
		s.acceptValue(arr);
		s.square(arr);
		
		
	}

}
