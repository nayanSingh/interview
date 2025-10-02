package testString;

import java.util.Scanner;

public class RevOfSentence {
	public static void main(String arg[]) {

		System.out.println("Enter any sentence for Reverce");
		@SuppressWarnings("resource")
		Scanner scanner = new Scanner(System.in);
		String[] words = scanner.nextLine().split(" ");
		for (int i = words.length - 1; i >= 0; i--) {
			System.out.print(words[i] + " ");
		}

	}
}
