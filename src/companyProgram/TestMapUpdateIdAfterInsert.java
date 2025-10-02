package companyProgram;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class TestMapUpdateIdAfterInsert {

	public static void main(String[] args) {

		Map<Customer, Integer> map = new HashMap<Customer, Integer>();
		Customer customer1 = new Customer(1, "Noida", 100);
		Customer customer2 = new Customer(2, "Mumbai", 10);
		Customer customer3 = new Customer(3, "Delhi", 50);
		Customer customer4 = new Customer(10, "Noida", 300);
		Customer customer5 = new Customer(2, "Mumbai", 400);
		System.out.println(customer1.hashCode());
		map.put(customer1, 1);
		System.out.println(map);
		System.out.println(customer1.hashCode());
		map.put(customer4, 2);
		System.out.println(map);
		System.out.println(map.size());
		System.out.println(customer4.hashCode());
		customer4.setId(1);
		System.out.println(map.size());
		System.out.println(map);
		System.out.println(map.get(customer1));

		Map<Customer, Integer> collect = map.entrySet().stream()
				.collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue(), (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(collect.size());
		System.out.println(collect);

	}

}
