package testString;

import java.util.Scanner;

public class RevOfSentenceWordsOnly {
	public static void main(String[] arg) {
		System.out.println("Enter any sentence for reverce of each words ");
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		String ar[] = scanner.nextLine().split(" ");

		for (int j = 0; j <= ar.length - 1; j++) {
			for (int i = ar[j].length() - 1; i >= 0; i--) {
				System.out.print(ar[j].charAt(i));
			}
			System.out.print(" ");
		}

	}

}
