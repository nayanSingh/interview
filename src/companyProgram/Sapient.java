package companyProgram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Sapient {

	public static void main(String[] args) {

		Map<String, List<Integer>> map = new HashMap<String, List<Integer>>();
		map.put("A", Arrays.asList(2, 3, 5, 7, 868, 8));
		map.put("B", Arrays.asList(22, 33, 45, 67, 88, 8));
		map.put("C", Arrays.asList(232, 533, 455, 67, 868, 68));

		List<Integer> numbers = map.entrySet().stream().flatMap(e -> e.getValue().stream())
				.collect(Collectors.toList());

		System.out.println(numbers);

	}

}
