package dec142DArray;

import java.util.Scanner;

public class Netflix {
	Scanner sc=new Scanner(System.in);
	
	private String planName;
	private double subscription;
	private int screenLimit;
	
	
	public Netflix() {
		
		// TODO Auto-generated constructor stub
	}
	public Netflix(String planName, double subscription, int screenLimit) {
		
		this.planName = planName;
		this.subscription = subscription;
		this.screenLimit = screenLimit;
	}
	public String getPlanName() {
		return planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}
	public double getSubscription() {
		return subscription;
	}
	public void setSubscription(double subscription) {
		this.subscription = subscription;
	}
	public int getScreenLimit() {
		return screenLimit;
	}
	public void setScreenLimit(int screenLimit) {
		this.screenLimit = screenLimit;
	}
	
	public void acceptNetflix(Netflix arr[]) {
		for(int i=0;i<arr.length;i++) {
			arr[i]=new Netflix();
			arr[i].acceptData();
			arr[i].Display();
		}
	}
	
	public  void acceptData() {
		System.out.println("enter the Plan name:");
		setPlanName(sc.next());
		System.out.println("Enter the Subscription price");
		setSubscription(sc.nextDouble());
		System.out.println("enter the ScreenLimit:");
		setScreenLimit(sc.nextInt());
		
	}
	public void Display() {
		System.out.println("plan name: "+getPlanName());
		System.out.println("subscription price: "+getSubscription());
		System.out.println("screenLimit: "+getScreenLimit());
	}
	
	public void asc(Netflix arr[]) {
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
			      if (arr[i].getSubscription()<arr[j].getSubscription()) {
			    	  Netflix netflix=arr[i];
			    	  arr[i]=arr[j];
			    	  arr[j]=netflix;
			      }
		}
	}
	
	

	}
}
