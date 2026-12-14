package dec142DArray;

public class NetflixMain {
	public static void main(String[] args) {
		
	
	Netflix n=new Netflix();
	Netflix arr[]=new Netflix[2];
	n.acceptNetflix(arr);
	
	n.asc(arr);
	System.out.println("netflix info in ascending of subscription price:");
	for(int i=0;i<arr.length;i++) {
		arr[i].Display();
	}
	}
}
