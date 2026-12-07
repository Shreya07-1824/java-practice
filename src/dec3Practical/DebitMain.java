package dec3Practical;

import java.util.Scanner;

public class DebitMain {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Debit d=new Debit();
		d.acceptdetails(sc);
		d.withdraw();
		d.display();
	}

}
