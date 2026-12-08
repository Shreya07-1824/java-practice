package dec8constructor;

import java.util.Scanner;

public class Car {
	
	private int id;
	private String name;
	private double price;
	
	public Car() {
		acceptdetails();
		display();
		
	}
	public Car(int id,String name,double price) {
		setId(id);
		setName(name);
		setPrice(price);
		display();
	}
	public void setId(int cid) {
		id=cid;
	}
	public void setName(String cname) {
		name=cname;
	}
	public void setPrice(double cprice) {
		price=cprice;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public double getPrice() {
		return price; 
	}
	
	
	public void acceptdetails() {
        Scanner sc=new Scanner(System.in);
		System.out.println("Enter Car id");
		setId(sc.nextInt());
		System.out.println("Enter Car Name:");
		setName(sc.next());
		System.out.println("Enter Price:");
		setPrice(sc.nextDouble());
		
	}
	
	public void display() {
		System.out.println("CarId is:"+getId());
		System.out.println("Car name is:"+getName());
		System.out.println("Car price is:"+getPrice());
		
	}
}



