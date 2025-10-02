package testString;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringPermutaion {

	public static void main(String[] args) {
		String str = "ABC";
		int l = 0;
		int r = str.length() - 1;
		int fixed, a = 0;
		if (str.length() == 1)
			System.out.println("Permutaion is " + 1);
		for (int i = l; i <= r; i++) {
			System.out.println(swap(str, a + l, a + i));
		}
	}

	private static String swap(String str, int i, int j) {
		String[] arr = str.split("");
		String firstChar = arr[i];
		String SecondChar = arr[j];
		String temp = firstChar;
		arr[i] = SecondChar;
		arr[j] = temp;
		String swapped = Arrays.asList(arr).stream().collect(Collectors.joining());
		return swapped;
	}

}
