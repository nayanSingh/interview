package work;

import java.util.Scanner;

public class RevString {
	public static void main(String[] arg) {
		System.out.println("Enter any sentence for reverce words on same place");
		Scanner scanner = new Scanner(System.in);
		String []ar = scanner.nextLine().split(" ");

		for (int j = ar.length - 1; j >= 0; j--) {
			for (int i = ar[j].length() - 1; i >= 0; i--) {
				System.out.print(ar[j].charAt(i));
			}
			System.out.print(" ");
		}

	}

}
