package dec10ArrayPractical;

import java.util.Scanner;

public class Square {
	
	
	public void square(int arr[]) {
		System.out.println("square of element of array is:");
		int j=0;
		for(int i=0;i<arr.length;i++) {
			arr[j]=arr[i]*arr[i];
			j++;
		}
		for (int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
	}
	
	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}

}
