package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListRemoveDuplicate {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1, 2, 3, 45, 67, 8, 2, 3);

		System.out.println(list);
		list=list.stream().distinct().collect(Collectors.toList());
		System.out.println(list);
	}
}
