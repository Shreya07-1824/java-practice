package dec10ArrayPractical;

import java.util.Scanner;

public class CountEven {
	
	
	public void even(int arr[]) {
		System.out.println("even numbers from array are");
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				count++;
			}

		}
		System.out.println("total even count is: " + count);
	}

	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}

}
