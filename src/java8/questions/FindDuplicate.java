package java8.questions;

import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class FindDuplicate {

	public static void main(String[] args) {
		List<Integer> myList = Arrays.asList(10, 15, 8, 49, 25, 98, 98, 32, 15);
		Map<Integer, Long> map = myList.stream().collect(Collectors.groupingBy(i -> i, Collectors.counting()));
		Optional<Entry<Integer, Long>> findFirst = map.entrySet().stream().filter(e -> e.getValue() > 1).findFirst();
		if (findFirst.isPresent())
			System.out.println(findFirst.get().getKey());
		
		Set<Integer> set=new HashSet<>();
		myList.stream().filter(e->!set.add(e)).forEach(e->System.out.println(e));
	}

}
