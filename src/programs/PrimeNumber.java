package programs;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String arg[]) {
		
		boolean isPrime = true;
		System.out.println("Enter any Number");
		Scanner scan = new Scanner(System.in);
		int number = scan.nextInt();
		for (int i = 2; i <= number - 1; i++) {
			if (number % i == 0) {
				System.out.println(number + " Not a prime number");
				isPrime = false;
				break;
			}
		}
		if (isPrime)
			System.out.println(number + " Is a Prime Number");

	}

}
