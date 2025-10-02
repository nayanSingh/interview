package rough;

import java.io.IOException;

public class Prime {

	public static void main(String agr[]) throws IOException {
		int input = System.in.read();
		int count = 0;
		for (int i = 2; i < input/2; i++) {
			if (input % i == 0) {
				count++;
				if (count == 2)
					break;
			}
		}
		if (count < 2)
			System.out.println("Prime");
		else
			System.out.println(" Not Prime");

	}

}
