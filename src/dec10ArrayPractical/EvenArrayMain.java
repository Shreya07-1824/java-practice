package dec10ArrayPractical;

import java.util.Scanner;

public class EvenArrayMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int arr[] = new int[size];

		System.out.println("Enter the array elements");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}

		EvenArray a = new EvenArray();
		a.even(arr);

	}

}
