package testString;

import java.util.Scanner;

public class All {
	public static void main(String []arg){
		System.out.println("Enter any String");
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		String ar[]=s.split("");
		for(int i=ar.length-1;i>=0;i--){
			System.out.print(ar[i]+"");
		}
		
		
	}

}
