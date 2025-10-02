package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestString {

	public static void main(String[] args) {
		String str = "java articles are awesome";
		List<String> list = Arrays.asList(str.split(" "));
		list=list.stream().flatMap(s->{
			List<String>l= Arrays.asList(s.split(""));
		   return l.stream();
		}).collect(Collectors.toList());
		long count = list.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting())).entrySet().stream()
				.filter(e -> e.getValue() == 1).count();
		System.out.println(count);
	}

}
