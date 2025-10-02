package programs;

import java.util.Scanner;
// Add array element by Scanner (nextInt() method will ask for input)
public class ArrayAddMultiValue {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int[] ar = new int[n];
		for (int i = 0; i < n; i++) {
			ar[i] = s.nextInt();
		}
		for (int i = 0; i < ar.length; i++) {
			System.out.println(ar[i]);
		}
	}
}
