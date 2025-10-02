package programs;

import java.util.Scanner;

public class Polindrome {
	public static void main(String arg[]) {
		int r,reverse = 0;
		System.out.println("Enter any number For check Polindrome");
		Scanner s = new Scanner(System.in);
		int number = s.nextInt();
		System.out.println(number);
		int temp = number;
		while (number>0) {
			r=number%10;
			reverse=reverse*10+r;
			number=number/10;
}
		if (reverse == temp)
			System.out.println(temp + ":- is a polyndrome number");
		else
			System.out.println(temp + ":- is not a polyndrome number");

	}

}
