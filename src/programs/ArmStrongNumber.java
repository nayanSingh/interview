package programs;

import java.util.Scanner;
//Sum of every digit cube of a number is equal to that number
public class ArmStrongNumber {
	static int arm;

	public static void main(String[] args) {
		System.out.println("Enter any number");
		Scanner in = new Scanner(System.in);
		int number = in.nextInt();
		System.out.println("You enter number " + number);
		calculate(number);
		if (number == arm)
			System.out.println(arm + " is ArmStrongNumber");
		else
			System.out.println(number + " is Not a ArmStrongNumber number");

	}

	static void calculate(int n) {
		if (n != 0) {
			
			int r = n % 10;
			int q = n / 10;
			arm = arm + (r * r * r);
			calculate(q);
		}

	}

}
