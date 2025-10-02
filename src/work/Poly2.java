package work;

import java.util.Scanner;

public class Poly2 {


	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String str=s.nextLine();
		System.out.println(str);
		String newStr="";
		for(int i=str.length()-1;i>0;i--)
		{
			char c=str.charAt(i);
			newStr =newStr.concat(String.valueOf(c));
			System.out.println(c);
		}
		if (str.equals(newStr))
			System.out.println("Polyndrom");
		else
			System.out.println("Not polyndrom");
				
	}


}
