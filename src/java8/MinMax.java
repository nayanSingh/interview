package java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class MinMax {

	public static void main(String[] args) {
		IntStream stream = Arrays.stream(new int[] { 2, 5, 1, 8, 5, 8, 3 });
		OptionalDouble o1 = stream.average();
		o1.ifPresentOrElse(System.out::println, () -> System.out.println("OK"));
		
		
		List<Person> persons = new ArrayList<>();

		persons.add(new Person("Nayan", null, 20));
		persons.add(new Person("Ravi", null, 24));
		persons.add(new Person("Anand", null, 26));
		
		Optional<Person> s= persons.stream().max((p1,p2)->(p1.getAge()>p2.getAge()?1:(p1.getAge()<p2.getAge()?-1:0)));
		System.out.println(s.get().getFirstName());
	}

}
