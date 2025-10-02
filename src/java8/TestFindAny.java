package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TestFindAny {
	
	public static void main(String[] args) {
		List<Person> persons=new ArrayList<Person>();
		persons.add(new Person("Nayan", "Singh", 32));
	//	persons.add(new Person("Anand", "Pandey", 29));
		persons.add(new Person("Ravi", "Gupta", 32));
		persons.add(new Person("Shudhansu", "Keshri", 33));
		persons.add(new Person("Pradeep", "Sonkar", 30));
		persons.add(new Person("Nitish", "Singh", 31));
		
		Optional<Person> filterList=persons.stream().filter(person->person.getAge()==32).findAny();
		if(filterList.isEmpty())
			System.out.println("Data Not Found");
		else
			System.out.println("Data Found");
	}

}
