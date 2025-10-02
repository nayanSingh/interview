package programs;

import java.util.Scanner;

public class OddEven {
	public static void main(String arg[]) {
		System.out.println("Enter any number");
		Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();

		if (number % 2 == 0)//getting remainder  
			System.out.println(number + "Even");
		else
			System.out.println(number + "Odd");
	}

}
