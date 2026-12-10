package dec10ArrayPractical;

import java.util.Scanner;

public class SmallestMain {
	public static void main(String[] args) {
		Smallest s= new Smallest();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int arr[]=new int[size];
		
		s.acceptValue(arr);
		int element=s.smallest(arr);
		System.out.println("smallest is:"+element);
		
	}

}
