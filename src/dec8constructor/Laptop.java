package dec8constructor;

import java.util.Scanner;

public class Laptop {
	private String brand;
	private String model;
	private double price;
	private int storage;
	
	public Laptop() {
		AcceptDetails();
		Display();
	}
	
	public void setBrand(String lbrand) {
		brand=lbrand;
	}
	public void setModel(String lmodel) {
		model=lmodel;
	}
	public void setPrice(double lprice) {
		price=lprice;
	}
	public void setStorage(int lstorage) {
		storage=lstorage;
		
	}
	public String getBrand() {
		return brand;
	}
	public String getModel() {
		return model;
	}
	public double getPrice() {
		return price;
	}
	public int getStorage() {
		return storage;
	}
	
	public void AcceptDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter brand:");
		setBrand(sc.next());
		System.out.println("Enter model:");
		setModel(sc.next());
		System.out.println("Enter price:");
		setPrice(sc.nextDouble());
		System.out.println("Enter storage:");
		setStorage(sc.nextInt());
		
	}
	
	public void Display() {
		System.out.println("brand is:"+getBrand());
		System.out.println("brand is:"+getModel());
		System.out.println("brand is:"+getPrice());
		System.out.println("brand is:"+getStorage());
		
	}

}
