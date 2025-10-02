package java8.nthNumber;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
// Nth Highest Number
public class FindNthHighest {
	
	public static void main(String[] args) {
		List<Integer> numbers=Arrays.asList(2,1,22,54,67,44,90,37,19,31,27);
		Optional<Integer> findFirst = numbers.stream().sorted(Collections.reverseOrder()).skip(2).limit(1).findFirst();
		System.out.println(findFirst.get());//3rd Highest Number
	}

}
