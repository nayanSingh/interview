package testString;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

//Check whether two Strings are anagram of each other
//Note: An anagram of a string is another string that contains the same characters, only the order of characters can be different
public class FindAnagram {

	public static void main(String[] args) {
		System.out.println("Enter First String Input");
		Scanner scanner = new Scanner(System.in);
		String s1 = scanner.next();
		System.out.println("Enter Second String Input");
		Scanner scanner1 = new Scanner(System.in);
		String s2 = scanner1.next();
		System.out.println(s1 + " " + s2);

		Map<String, Long> map1 = Arrays.asList(s1.split("")).stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		Map<String, Long> map2 = Arrays.asList(s2.split("")).stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		if (map1.size() == map2.size()) {
			if (map1.entrySet().stream().allMatch(e -> map2.get(e.getKey()) == e.getValue()))
				System.out.println("Anagram");
			else
				System.out.println("Not Anagram");
		} else {
			System.out.println("Not Anagram");
		}

		scanner.close();
		scanner1.close();

	}

}
