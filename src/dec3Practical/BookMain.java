package dec3Practical;

import java.util.Scanner;

public class BookMain {
	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	Book b=new Book();
	b.acceptdetails(sc);
	b.booktotal();
	b.display();

}
}
