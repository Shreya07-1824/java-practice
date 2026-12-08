package dec8constructor;

import java.util.Scanner;

public class Book {
	private int id;
	private String name;
	private String author;
	
	public Book() {
		acceptdetails();
		display();
		
	}
	public Book(int id,String name,String author) {
		setId(id);
		setName(name);
		setAuthor(author);
		display();
	}
	public void setId(int bid) {
		id=bid;
	}
	public void setName(String bname) {
		name=bname;
	}
	public void setAuthor(String bauthor) {
		author=bauthor;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getAuthor() {
		return author; 
	}
	
	
	public void acceptdetails() {
        Scanner sc=new Scanner(System.in);
		System.out.println("Enter book id");
		setId(sc.nextInt());
		System.out.println("Enter Book Name:");
		setName(sc.next());
		System.out.println("Enter author name:");
		setAuthor(sc.next());
		
	}
	
	public void display() {
		System.out.println("BookId is:"+getId());
		System.out.println("Book name is:"+getName());
		System.out.println("Book author is:"+getAuthor());
		
	}
}
