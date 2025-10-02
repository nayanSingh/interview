package programs;

import java.util.Scanner;

public class Factoriasl {
	public static void main(String arg[]) {
		System.out.println("Enter number to know factotial:-");
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		int n = scanner.nextInt();
		long f = 1;
		for (int i = 1; i <= n; i++) {
			System.out.print(f + "*" + i + "=");
			f = f * i;
			System.out.println(f);
		}
		System.out.println("Final Result is=" + f);

	}

}
