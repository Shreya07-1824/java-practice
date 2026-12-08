package dec8constructor;

public class Count {
	
	static int count=0;
	public Count() {
		count+=1;
		
	}
	
	public void display() {
		System.out.println("total object created is:"+count);
	}

}
