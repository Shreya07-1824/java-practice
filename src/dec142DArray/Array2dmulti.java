package dec142DArray;

import java.util.Scanner;

public class Array2dmulti {
	Scanner sc =new Scanner(System.in);
	public static void main(String[] args) {
		int a[][]=new int[3][3];
		int b[][]=new int[3][3];
		int d[][]=new int[3][3];
		
		Array2dmulti c=new Array2dmulti();
		c.acceptArray(a);
		c.acceptArray(b);
		c.showData(a);
		c.showData(b);
		c.multi(a, b, d);
		c.showData(d);
		
		
		
	}
	
	public void acceptArray(int x[][]) {
		for(int i=0;i<x.length;i++) {
			for(int j=0;j<x[i].length;j++) {
				x[i][j]=sc.nextInt();
			}
		}
	}
	public void showData(int x[][]) {
		System.out.println("value of array");
		for(int i=0;i<x.length;i++) {
			for(int j=0;j<x[i].length;j++) {
				System.out.print(x[i][j]+" ");
			}
			System.out.println(" ");
		}
	}
	public void multi(int x[][],int y[][],int z[][]) {
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				z[i][j]=x[i][j]*y[i][j];
			}
		
	}

}
}
