package java8.groupingBy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class TestGroupByObject {

	public static void main(String[] args) {
		
		List<Employee> students = new ArrayList<Employee>();
		students.add(new Employee(1, 50,0, "Joe",""));
		students.add(new Employee(2, 30,0, "Toko",""));
		students.add(new Employee(3, 20,0, "Mike",""));
		students.add(new Employee(4, 50,0, "Joe",""));
		students.add(new Employee(5, 15,0, "Henarry",""));

		//System.out.println(students);
		
		/// Return List By Default
		Map<Integer, List<Employee>> map1 = students.stream()
				.collect(Collectors.groupingBy(emp -> emp.getAge()));
		System.out.println(map1);
		System.out.println();
		
		/// Map value Count 
		Map<Integer, Long> map = students.stream()
				.collect(Collectors.groupingBy(emp -> emp.getAge(),Collectors.counting()));
		System.out.println(map);
		System.out.println();
		
		
		// Return Unique Map due to set
		Map<Integer, Set<Employee>> map2 = students.stream()
				.collect(Collectors.groupingBy(emp -> emp.getAge(), Collectors.toSet()));
		System.out.println(map2);
		System.out.println();
		
		
		////Return Ordered Map
		Map<Integer, Set<Employee>> map3 = students.stream()
				.collect(Collectors.groupingBy(emp -> emp.getAge(),TreeMap::new, Collectors.toSet()));
		System.out.println(map3);
		
		////////Average salary
		
		Map<Integer, Double> myMap = students.stream().collect(Collectors.groupingBy(e->e.getAge(),Collectors.averagingInt(e->e.getAge())));
		System.out.println(myMap);
		
		System.out.println(students.stream().max((e1,e2)->(e1.getAge()>e2.getAge())?1:(e1.getAge()<e2.getAge())?-1:0).get());
	}

}
