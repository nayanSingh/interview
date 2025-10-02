package companyProgram;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MPhasis {
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(1,2,3,4,5,6);
		Predicate<Integer> predicate=e->e%2==0;
		Integer sum = list.stream().filter(predicate).collect(Collectors.summingInt(Integer::intValue));
		System.out.println(sum);
		
		
	}
	
//	EmployeeRepository extends JPARepository<,Employee>

}
