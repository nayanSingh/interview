package java8.groupingBy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] arg) {

		List<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1, 34, 500000, "Nayan", "A"));
		list.add(new Employee(6, 30, 600000, "Nishant", "B"));
		list.add(new Employee(2, 20, 400000, "Muskaan", "A"));
		list.add(new Employee(3, 50, 400000, "Pawnesh", "B"));
		list.add(new Employee(4, 30, 700000, "Ravi", "B"));
		list.add(new Employee(7, 26, 300000, "Anand", "B"));
		list.add(new Employee(7, 26, 100000, "Anand", "B"));

		Map<Integer, List<Employee>> map = list.stream().collect(Collectors.groupingBy(s -> s.getAge()));
		System.out.println(map);

		Map<Integer, Long> map1 = list.stream().collect(Collectors.groupingBy(s -> s.getAge(), Collectors.counting()));

		System.out.println(map1);
		/// Ordered by age
		Map<Integer, Long> map3 = list.stream()
				.collect(Collectors.groupingBy(s -> s.getAge(), TreeMap<Integer, Long>::new, Collectors.counting()));

		System.out.println(map3);

		Map<Integer, Set<Employee>> map2 = list.stream()
				.collect(Collectors.groupingBy(s -> s.getAge(), Collectors.toSet()));
		System.out.println(map2);

	}

}
