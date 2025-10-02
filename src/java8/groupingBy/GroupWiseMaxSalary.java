package java8.groupingBy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupWiseMaxSalary {

	public static void main(String[] args) {

		List<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(1, 34, 500000, "Nayan", "A"));
		list.add(new Employee(6, 30, 600000, "Nishant", "B"));
		list.add(new Employee(2, 20, 400000, "Muskaan", "A"));
		list.add(new Employee(3, 50, 400000, "Pawnesh", "B"));
		list.add(new Employee(4, 30, 700000, "Ravi", "B"));
		list.add(new Employee(7, 26, 300000, "Anand", "B"));
		list.add(new Employee(7, 26, 100000, "Anand", "B"));

		Map<String, List<Employee>> map5 = list.stream().collect(Collectors.groupingBy(s -> s.getDept()));

		map5.forEach((d, eList) -> {
			System.out.println(d + " " + eList.stream()
					.max((a1, a2) -> (a1.getSal() > a2.getSal()) ? 1 : (a1.getSal() < a2.getSal() ? -1 : 0)).get());
		});

		List<Employee> deptWiseEmpList = map5.entrySet().stream()
				.map(e -> e.getValue().stream()
						.max((a1, a2) -> (a1.getSal() > a2.getSal()) ? 1 : (a1.getSal() < a2.getSal() ? -1 : 0)).get())
				.collect(Collectors.toList());

		System.out.println(deptWiseEmpList);
		
	Map<String, Optional<Employee>> map = list.stream().collect(Collectors.groupingBy(e->e.getDept(),Collectors.maxBy(Comparator.comparingInt(Employee::getSal))));
	map.forEach((k,v)->{
		System.out.println("Department:"+k+ "   "+v.get());
	});
	}

}
