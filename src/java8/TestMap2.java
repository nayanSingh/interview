package java8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestMap2 {
	
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
	    map.put(1, "linode.com");
	    map.put(2, "heroku.com");
	    map.put(3, "heroku.com");
	    String equalTo="heroku.com";
	    List<String> list=map.entrySet().stream().filter(e->e.getValue().equals(equalTo)).map(x->x.getValue()).collect(Collectors.toList());
	    System.out.println(list);

	    String result=map.entrySet().stream().filter(e->e.getValue().equals(equalTo)).map(x->x.getValue()).collect(Collectors.joining(":"));
		System.out.println(result);
		
		Map<Integer, String> collect = map.entrySet().stream()
				.filter(x -> x.getKey() == 3)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.println(collect);
		
		//List To Map
		List<Person> persons = new ArrayList<>();
		persons.add(new Person("Nayan", null, 20));
		persons.add(new Person("Ravi", null, 24));
		persons.add(new Person("Anand", null, 26));
		//persons.add(new Person("Golu", null, 20));
		
		Map<Integer, String> ageMap=persons.stream().collect(Collectors.toMap(Person::getAge, Person::getFirstName));
		ageMap.put(20, "Golu");
		System.out.println(ageMap);
	}

}
