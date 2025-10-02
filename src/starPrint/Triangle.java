package starPrint;

import java.util.Scanner;

public class Triangle {
	public static void main(String arg[]) {
		System.out.println("Enter Any Number");
		Scanner s=new Scanner(System.in);
		int number = s.nextInt();
		int temp = number;
		for (int row = 1; row <= number; row++) {
			for (int k = 1; k < temp; k++) {
				System.out.print(" ");

			}
			temp--;
			for (int i = 1; i <= 2 * row - 1; i++)
				System.out.print("*");
			System.out.println();

		}

	}

}

// *
// * *
// * * *
// * * * *
// * * * * *
