package dec142DArray;

import java.util.Scanner;

public class Array2d {
	public static void main(String[] args) {
		int a[][]=new int[3][3];
		int b[][]=new int[3][3];
		int c[][]=new int[3][3];
		System.out.println(a.length);
		Array2d ar=new Array2d();
		ar.acceptArray(a);
		ar.acceptArray(b);
		ar.showData(a);
		ar.showData(b);
		ar.addArray(a,b,c);
		ar.showData(c);
		
	}
	
	public void addArray(int x[][],int y[][],int z[][]) {
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				z[i][j]=x[i][j]+y[i][j];
			}
		}
	}
	
	public void showData(int y[][]) {
		System.out.println("value of array");
		for(int i=0;i<y.length;i++) {
			for(int j=0;j<y[i].length;j++) {
				System.out.print(y[i][j]+" ");
			}
			System.out.println(" ");
		}
	}
	public void acceptArray(int y[][]) {
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<y.length;i++) {
			for(int j=0;j<y[i].length;j++) {
				y[i][j]=sc.nextInt();
			}
			
		}
	}

}
