package testString;

import java.util.Scanner;

public class RevOfSentenceWithWord {

	public static void main(String[] arg) {
		System.out.println("Enter any sentence for reverce words on same place");
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		String str = scanner.nextLine();
		String[] ar = str.split(" ");

		// Long Process
		for (int j = ar.length - 1; j >= 0; j--) {
			for (int i = ar[j].length() - 1; i >= 0; i--) {
				System.out.print(ar[j].charAt(i));
			}
			System.out.print(" ");
		}

		// Short Process
		System.out.println();
		String[] ar1 = str.split("");
		for (int j = ar1.length - 1; j >= 0; j--) {
			System.out.print(ar1[j]);
		}

	}

}
