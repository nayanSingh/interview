package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Sopra {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 3, 4, 6, 7, 8, 9, 10, 11, 12);
		Stream<Integer> stream = list.stream().filter(i -> i % 3 == 0).limit(3);
		stream.forEach(i -> System.out.println(i));
		System.out.println(list);
	}

}
