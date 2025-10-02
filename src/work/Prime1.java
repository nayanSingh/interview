package work;

import java.util.Scanner;

public class Prime1 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		boolean prime = true;
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				System.out.println(num+" divided by"+i);
				prime = false;
				break;
			}
		}
		if (prime||num==2)
			System.out.println("Prime");
		else
			System.out.println("Not Prime");

	}
}
