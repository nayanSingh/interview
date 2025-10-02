package exception;

import java.util.Scanner;

public class NewException {
	public static void main(String arg[]) {
		System.out.println("Enter any String");
		Scanner scan = new Scanner(System.in);
		try {
			int a = scan.nextInt();
			if (a == 0)
				throw new NayanException();
			System.out.println(10 / a);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
