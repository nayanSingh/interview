package java8.sorted;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestSorted {

	public static void main(String[] args) {
		List<Integer> myList = Arrays.asList(10, 15, 8, 49, 25, 98, 98, 32, 15);
		myList.stream().sorted().forEach(i -> System.out.println(i));
		System.out.println("//");
		myList.stream().sorted(Collections.reverseOrder()).forEach(i -> System.out.println(i));

		List<String> strList = Arrays.asList("cdabab", "aabcd", "abdc");
		System.out.println("Below geven input list");
		System.out.println(strList);
		List<String> list1 = strList.stream().sorted().collect(Collectors.toList());
		System.out.println("Sorted String list by alphabet");
		System.out.println(list1);// Sort by Alphabet not length

		// Sort by String length
		List<String> sortByLengthList = strList.stream()
				.sorted((e1, e2) -> e1.length() > e2.length() ? 1 : (e1.length() < e2.length() ? -1 : 0))
				.collect(Collectors.toList());
		System.out.println("Sorted String list by string length");
		System.out.println(sortByLengthList);

		// Sort by String length using Comparator Interface Comparing method
		List<String> sortByLengthList1 = strList.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
		System.out.println("Sort by String length using Comparator Interface Comparing method");
		System.out.println(sortByLengthList1);
	}

}
