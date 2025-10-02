package immutable;

import java.util.HashMap;
import java.util.Map;

public class Main {

	public static void main(String[] args) {

		Map<Employee, String> map = new HashMap<>();
		Employee employee=new Employee("Nayan");
	    map.put(employee, "Java Developer");
	    System.out.println(map.get(employee));
	    System.out.println(employee.hashCode());
	    
	   /// employee.setName("Singh");
	    employee=new ChildEmp("Singh");
	    System.out.println(map.get(employee));
	    System.out.println(employee.hashCode());

	}

}
