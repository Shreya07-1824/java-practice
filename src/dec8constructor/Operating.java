package dec8constructor;

import java.util.Scanner;

public class Operating {
	private String name;
	private double version;
	private String developer;

	public Operating() {
		acceptdetails();
		display();
	}
	
	public Operating(String name,double version,String developer) {
		setName(name);
		setVersion(version);
		setDeveloper(developer);
		display();
	}

	public void setName(String oname) {
           name=oname;
	}

	public void setVersion(double oversion) {
            version=oversion;
	}

	public void setDeveloper(String odeveloper) {
            developer=odeveloper;
	}
	public String getName() {
		return name;
	}
	public double getVersion() {
		return version;
	}
	public String getDeveloper() {
		return developer;
	}
	
	
	public void acceptdetails() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Name:");
		setName(sc.next());
		System.out.println("Enter version:");
		setVersion(sc.nextDouble());
		System.out.println("Enter developer:");
		setDeveloper(sc.next());
	}
	
	public void display() {
		System.out.println("Name is:"+getName());
		System.out.println("Version is:"+getVersion());
		System.out.println("Developer is:"+getDeveloper());
	}

}
