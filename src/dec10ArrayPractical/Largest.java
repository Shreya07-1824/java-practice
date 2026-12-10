package dec10ArrayPractical;

import java.util.Scanner;

public class Largest {
	
	
	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}
	
	public void largest(int arr[]) {
		int largest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		System.out.println("largest element of array is:"+largest);
	}

}
