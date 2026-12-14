package dec142DArray;

import java.util.Scanner;

public class RevArray {
	Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		int arr[]=new int[5];
		RevArray a=new RevArray();
		a.acceptArray(arr);
		a.RevArray(arr);
		
	}
		
	public void acceptArray(int arr[]) {
			
			for(int i=0;i<arr.length;i++) {
				arr[i]=sc.nextInt();
			}
		}
	public void RevArray(int arr[]) {
		int i=0;
		int j=arr.length-1;
		
		while(i<j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		    i++;
		    j--;
		    
		}
		for(int k=0;k<arr.length;k++) {
			System.out.println(arr[k]);
		}
	}
}



