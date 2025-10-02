package work;

import java.util.Scanner;

public class Prime2 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num = s.nextInt();
		boolean prime = true;
		for (int i = 2; i < num; i++) {
			if (num % i == 0) {
				System.out.println("DIVIDED BY:"+i);
				prime = false;
				break;
			}
		}
		if (prime)
			System.out.println("Prime");
		else
			System.out.println("Not prime");
	}
}
