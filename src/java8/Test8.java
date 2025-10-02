package java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee {
	int age;
	String name;

	Employee(int age, String name) {
		this.name = name;
		this.age = age;

	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Employee [age=" + age + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	
	
	
	

}
//We need to print only distinct elements using java 8 stream(coding question)
//Second highest Element in array using java 8 stream(coding question)
public class Test8 {

	public static void main(String[] args) {
		List<Employee> list = new ArrayList<Employee>();
		list.add(new Employee(25, "Laxman"));
		list.add(new Employee(24, "Arjun"));
		list.add(new Employee(23, "Ram"));
		list.add(new Employee(25, "Laxman"));
		list.add(new Employee(23, "Krishna"));
		
		System.out.println(list);
		list=list.stream().distinct().collect(Collectors.toList());
		System.out.println(list);
	Optional<Employee> findFirst = list.stream().distinct().sorted((e1,e2)->e1.getAge()>e2.getAge()?-1:(e1.getAge()<e2.getAge()?1:0)).findFirst();
		System.out.println(findFirst.get());
		
	
	}

}
