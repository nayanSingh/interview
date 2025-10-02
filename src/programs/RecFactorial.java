package programs;

import java.util.Scanner;

public class RecFactorial {

	public static void main(String arg[]) {
		System.out.println("Enter any number");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int f = fact(n);
		System.out.println(f);

	}
	

	static int fact(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n * fact(n - 1);
			//Internal Working
			// number * fact(number-1)
			// number *number* fact(number-1)
			// number *number*number* fact(number-1)
			// number *number*number* number
			//Example for 4
			// 4 * fact(4-1)
			// 4 * 3 * fact(3-1)
		    // 4 * 3 * 2 * fact(2-1)
			// 4 * 3 * 2 * 1
			
		}

	}
}
