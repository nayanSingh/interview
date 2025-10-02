package companyProgram;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
  class Department{
  private String name;
	  
  }

@Data
@AllArgsConstructor

class Employee1{
	
	private String name;
	private Float sal;
	private Department department;
	
}
public class ACT21GroupingBy {

		public static void main(String[] args) {
			
			List<Employee1> list=new ArrayList<Employee1>();
			Department d=new Department("Math");
			list.add(new Employee1("Ram", 20.2f, d));
			list.add(new Employee1("Dindayal", 50.2f, d));
			Department d1=new Department("Bio");
			list.add(new Employee1("Shyam", 20.2f, d1));
			
	Map<String, Double> map = list.stream().collect(Collectors.groupingBy(e->e.getDepartment().getName(),Collectors.averagingDouble(e->e.getSal())));
			
	System.out.println(map);
			
		}
	

}
