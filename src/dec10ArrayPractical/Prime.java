package dec10ArrayPractical;

import java.util.Scanner;

public class Prime {
	
	
	public void acceptValue(int arr[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the array elements");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
	}
	
	public void prime(int arr[]) {
		
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=1;j<=arr[i];j++) {
				if (arr[i]%j==0) {
					count++;
				}
			}
			
		if (count==2) {
			System.out.println(arr[i]);
		}
		
		}
		
	}
}
