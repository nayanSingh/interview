package componyProgram.iris;

import java.util.HashMap;
import java.util.Map;

public class TestMap {
	
	public static void main(String[] args) {
		Map<Employee, String> map=new HashMap<Employee, String>();
		Address add=new Address();
		add.setCity("Chunar");
		map.put(new Employee(0, "Nayan",add), "Nayan");
		Employee e=new  Employee(1, "Anand",add);
		map.put(e, "Anand");
		map.put(new Employee(3, "Ravi",add), "Ravi");
		map.put(new Employee(1, "Anand",add), "Anand1");
		System.out.println(map);
		
	}

}
