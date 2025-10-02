package java8;

import java.util.stream.Stream;

public class FindFirst {
	public static void main(String[] args) {
		Stream<Integer> str = Stream.of(1, 2, 4, 5, 6);
		
		System.out.println(str.filter(i->i%2==0).findFirst().orElse(0));

	}
}
