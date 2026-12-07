package dec3Practical;

import java.util.Scanner;

public class Debit {
	private double balance;
	private int  tid;
	private double amount;
	private String acctype;
	private int pin;
	
	
	public void setBalance(double dbalance) {
		balance=dbalance;
	}
	public void setTid(int dtid) {
		tid=dtid;
		
	}
	
	public void setAmount(double damount) {
		amount=damount;
	}
	
	public void setAcctype(String dacctype) {
		acctype=dacctype;
	}
	public void setPin(int dpin) {
		pin=dpin;
	}
	
	public double getBalance() {
		return balance;
	}
	public int getTid() {
		return tid;
		
	}
	public double getAmount() {
		return amount;
		
	}
	public String getAcctype() {
		return acctype;
	}
	public int getPin() {
		return pin;
	}
	
	public void withdraw() {
		balance-=getAmount();
	}
	
	
	public void acceptdetails(Scanner sc) {
		System.out.println("Enter balance");
		setBalance(sc.nextDouble());
		
		System.out.println("Enter id");
		setTid(sc.nextInt());
		
		System.out.println("Enter Amount:");
		setAmount(sc.nextDouble());
		
		System.out.println("Enter  AccountType");
		setAcctype(sc.next());
		
		System.out.println("Enter Pin");
		 setPin(sc.nextInt());
		 
		 
		
	}
	
	public void display() {
		System.out.println("Total Balance:"+getBalance());
		System.out.println("Transaction id:"+getTid());
		System.out.println("Amount Withdrawed:"+getAmount());
		System.out.println("Account Type:"+getAcctype());
		System.out.println("Pin:"+getPin());
	}
	

}
