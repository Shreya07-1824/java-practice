package dec3Practical;

import java.util.Scanner;

public class Book {
	private int  id;
	private String name;
	private String author;
	private int qty;
	private double price;
	private double total;
	
	
	public void  setId(int bid) {
		id=bid;
		
	}
	public int getId() {
		return id;
	}
	
	public void setName(String bname) {
		name=bname;
		
	}
	public String getName() {
		return name;
	}
	
	public void setAuthor(String bauthor) {
		author=bauthor;
		
	}
	public String getAuthor() {
		return author;
	}
	
	public void setQty(int bqty) {
		qty=bqty;
	}
	public void setPrice(double bprice) {
		price=bprice;
	}
	public void setTotal(double btotal) {
		total=btotal;
	}
	public int getQty() {
		return qty;
	}
	
	public double getPrice() {
		return price;
	}
	
	public double getTotal() {
		return total;
	}
	
	public void booktotal() {
		setTotal(getQty()*getPrice());
	}
	
	public void acceptdetails(Scanner sc) {
		System.out.println("Enter id");
		setId(sc.nextInt());
		
		System.out.println("Enter name:");
		setName(sc.next());
		
		System.out.println("Enter  author:");
		setAuthor(sc.next());
		
		System.out.println("Enter quantity");
		 setQty(sc.nextInt());
		 
		 System.out.println("Enter price:");
		 setPrice(sc.nextDouble());
		 
		 
		
	}
	
	public void display() {
		System.out.println("Id is:"+getId());
		System.out.println("Name is:"+getName());
		System.out.println("Author is:"+getAuthor());
		System.out.println("Quantity:"+getQty());
        System.out.println("price:"+getPrice());
        System.out.println("total:"+getTotal());
	}

}
