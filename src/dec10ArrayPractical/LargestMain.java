package dec10ArrayPractical;

import java.util.Scanner;

public class LargestMain {
	public static void main(String[] args) {
		
	Largest l=new Largest();
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the size of array");
	int size = sc.nextInt();
	int arr[]=new int[size];
	
	l.acceptValue(arr);
	l.largest(arr);

}
}
