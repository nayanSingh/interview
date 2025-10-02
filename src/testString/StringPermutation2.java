package testString;

public class StringPermutation2 {

	public static void stringPermutation(String input) {
		stringPermutation("", input);
	}

	private static void stringPermutation(String permutaion, String input) {
		System.out.println(permutaion);
		if (input.length() == 0) {
			// System.out.println(permutaion);
		} else {
			for (int i = 0; i < input.length(); i++) {
				System.out.println(input.substring(0, i));
				System.out.println(input.substring(i + 1, input.length()));
				stringPermutation(permutaion + input.charAt(i),
						input.substring(0, i) + input.substring(i + 1, input.length()));
			}
		}
	}

	public static void main(String[] args) {
		stringPermutation("AB");
//		System.out.println("A".substring(0,0));
//		System.out.println("AB".substring(1,1));
	}

}
