package dec16MutableString;

public class A {
     public static void main(String[] args) {
    	 StringBuilder stringbuilder;
		StringBuffer stringBuffer;
		String string=new String("Orange is a fruit.");
		StringBuffer s=new StringBuffer(string);
		System.out.println(s);
		s.append(33.11);
		s.setCharAt(5,'i');
		s.reverse();
		s.deleteCharAt(5);
		s.delete(5, 8);
		s.replace(6, 8, "mango");
		s.insert(1, 1000);
		System.out.println(s);
		
		
		
		
	}
}
