package companyProgram;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Find Duplicate Number
public class Solulver_DuplicateNumber {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(2, 5, 6, 2, 2, 323, 68, 5, 4);
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
//		for (int n : list) {
//			Integer num = map.get(n);
//			if (num == null)
//				map.put(n, n);
//			else
//				System.out.println(n);
//		}

		list.stream().filter(i -> map.put(i, i) == i).distinct().forEach(i -> System.out.println(i));
		System.out.println("Using Set");
		Set<Integer> set = new HashSet<>();
		list.stream().filter(e -> !set.add(e)).distinct().forEach(System.out::println);

		
	}

}
