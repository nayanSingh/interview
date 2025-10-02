package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;

public class ListToMapAndMergeValueForSameKey {
	public static void main(String[] args) {

		List<Student> students = new ArrayList<Student>();
		students.add(new Student("Nayan", 32));
		students.add(new Student("Ravi", 30));
		students.add(new Student("Vikash", 31));
		students.add(new Student("Vikash", 32));

		/// BinaryOperator merging value of same keys (Merging values 31 and 32 for key
		/// Vikash
		students.stream().collect(Collectors.toMap(s -> s.getName(), s -> s.getAge(), new BinaryOperator<Integer>() {
			@Override
			public Integer apply(Integer v1, Integer v2) {
				return v2;
			};
		})).forEach((a, b) -> {
			System.out.println(a + "---" + b);
		});
		
		System.out.println("Concise code for binary operator");
		
		/// Concise code for binary operator
		students.stream().collect(Collectors.toMap(s -> s.getName(), s -> s.getAge(),(v1,v2)->v2)).forEach((a, b) -> {
			System.out.println(a + "---" + b);
		});
	}

}
