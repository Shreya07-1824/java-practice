package dec16MutableString;

import java.util.Scanner;

public class Vowel {
	public static void main(String[] args) {
		System.out.println("Enter the string");
	
	Scanner sc=new Scanner(System.in);
	String s=sc.nextLine();
	System.out.println(s);
	Vowel v=new Vowel();
	v.vowel(s);
	v.countSpace(s);
	v.conversion(s);
	v.Pattern(s);
	v.revWords(s);
	v.revsline(s);
	v.removespace(s);
	v.removespecial(s);

}	
	
	public void vowel(String s) {
	String vowel="aeiouAeiou";
	for(int i=0;i<s.length();i++) {
		for(int j=0;j<vowel.length();j++) {
			if (s.charAt(i)==vowel.charAt(j)) {
				System.out.println(vowel.charAt(j));
				break;
			    }
		   }
   
	}
	
	}
	
	public void countSpace(String s) {
	   int 	count=0;
	   for(int i=0;i<s.length();i++) {
		   char ch=s.charAt(i);
		   if (ch==' ') {
			   count++;
		   }
	   }
	   System.out.println("total space count is"+count);
		
	}
	public void conversion(String s) {
		String s1="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if (ch>='A' && ch<='Z') {
				ch=(char)(ch+32);
				
			}
			s1=s1+ch;
			
		}
		System.out.println(s1);
		
	}
	
	public void Pattern(String s) {
		    String result="";
			String arr[]=s.split(" ");
			for(int i=0;i<s.length();i++) {
				 if (i == 0 || s.charAt(i - 1) == ' ') {
		                result = result + Character.toUpperCase(s.charAt(i));
		            } 
		            else {
		                result = result + Character.toLowerCase(s.charAt(i));
		            }
		        }
			System.out.println("title case is:"+result);

					
			}
	
	public void revWords(String s) {
		String result="";
		String arr[]=s.split(" ");
		for(int i=0;i<arr.length;i++) {
			String word=arr[i];
			for(int j=word.length()-1;j>=0;j--) {
				result+=word.charAt(j);
				
			}
			result+=" ";
		}
		System.out.println(result);
		
		
	}
	
	public void revsline(String s) {
		String result="";
		String arr[]=s.split(" ");
		for(int i=arr.length-1;i>=0;i--) {
			
			result+=arr[i];
			result+=" ";
			
		}
		System.out.println(result);
	}
	
	public void removespace(String s) {
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if (ch!=' ') {
				result+=ch;
			}
			
		}
		System.out.println(result);
	}
	
	public void removespecial(String s) {
		String result="";
		String special="!@#$%^&*?";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			boolean isSpecial=false;
			for(int j=0;j<special.length();j++) {
				
			
			if (ch==special.charAt(j)) {
				 isSpecial=true;
			}
			
			
		}
		
		if(!isSpecial) {
			result+=ch;
		}
		
	}
		System.out.println(result);
	}
		
	}
	
	

