package nov3homework;

import java.util.Scanner;

class BankMain {
	private int balance;
	String name;
	int accno;
	String acctype;
	int pin;
	
	public void setBalance(int balance)
	{
		balance=balance;
		
	}
	
	public int getBalance() {
		return balance;
		
	}
	
	public void display() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the balance");
		balance=sc.nextInt();
		System.out.println("Enter account holders Name");
		name=sc.next();
		System.out.println("Enter the Acoount Number");
		accno=sc.nextInt();
		System.out.println("enter account type:");
		acctype=sc.next();
		System.out.println("Enter the pin:");
		pin=sc.nextInt();
		
		
		if (acctype.equals("saving") && balance>500) {
			setBalance(balance);
			
		}
		else if(acctype.equals("current")  && balance>1000) {
			setBalance(balance);
		}
		else {
			System.out.println("please maintain balance in acc");
			return;
		}
		
		System.out.println("balance: "+getBalance());
		System.out.println("Name: "+name);
		System.out.println("Account Number: "+accno);
		System.out.println("Account Type: "+acctype);
		System.out.println("pin: "+pin);
		
	}
	
	public void withdraw() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the amount to withdraw");
		int withdrawAmt=sc.nextInt();
		
		System.out.println("Enter the pin");
		int withpin=sc.nextInt();
	
		if (withdrawAmt<=balance && withdrawAmt>0 && withpin==pin) {
			if (withpin!=pin) {
				System.out.println("wrong pin");
			}
			else {
			balance-=withdrawAmt;
			System.out.println("balance after withdraw is :"+balance);
			
			}
		}
		
		else {
			System.out.println("insufficient balance");
		}
	}
	public void deposite() {
		Scanner sc=new Scanner(System.in);
		int depositAmt=sc.nextInt();
		if (depositAmt>0) {
		   balance+=depositAmt;
		   System.out.println("balance after deposite is :"+balance);
	}
	
	

}
}

public class BankAcc{
	public static void main(String[] args) {
		BankMain b=new BankMain();
		b.display();
		b.withdraw();
		b.deposite();
		
		
		
		
		
		
		
	}
}


	
	
