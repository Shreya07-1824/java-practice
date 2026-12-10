package dec10ArrayPractical;

import java.util.Scanner;

public class Smallest {
	
	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}
	
	public int smallest(int arr[]) {
		int smallest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		return smallest;
	}

}
