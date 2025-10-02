package programs;

import java.util.Scanner;

public class TestResverOfString {
	public static void main(String arg[]) {
		System.out.println("Enter String");
		Scanner scan = new Scanner(System.in);
		String number = scan.nextLine();
		// StringBuffer b=new StringBuffer(number);
		// System.out.print(b.reverse());
		String[] arr = number.split(" ");
		String reverce = "";
		String ans = " ";
		for (int j = 0; j <= arr.length - 1; j++) {
			for (int i = arr[j].length() - 1; i >= 0; i--) {
				reverce = reverce + arr[j].charAt(i);
			}
			ans =ans+" "+ reverce;
			reverce = "";
		}
		System.out.print(ans);

	}

}
