package testString;

import java.util.Scanner;
//racecar
public class Polyndrom {
	public static void main(String []arg){
		System.out.println("Enter any String");
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
    String rev="";
		for(int i=s.length()-1;i>=0;i--){
			rev+=s.charAt(i);
		}
		if(s.equals(rev))
			System.out.println(s+" Is a Polyndrom String in equals method ");
		else
			System.out.println(s+" Not a Polyndrom String in equals method");
		
		if(s.equalsIgnoreCase(rev))
			System.out.println(s+" Is a Polyndrom String in equalsIgnoreCase method ");
		else
			System.out.println(s+" Not a Polyndrom String equalsIgnoreCase method");
		
		
	}


}
