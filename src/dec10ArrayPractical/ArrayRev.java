package dec10ArrayPractical;

import java.util.Scanner;

public class ArrayRev {
	
	
	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}
	
	public void revarray(int arr[]) {
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
		}
	}

}
