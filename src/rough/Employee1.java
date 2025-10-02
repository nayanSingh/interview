package rough;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Employee1 {
	
	private String name;
	private int age;
	
	public Employee1(String name,int age) {
		this.name=name;
		this.age=age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee1 other = (Employee1) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
	
	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", age=" + age + "]";
	}
	public static void main(String[] args) {
		List<Employee1> list=new ArrayList<Employee1>();
		list.add(new Employee1("Nayan", 50));
		list.add(new Employee1("Ravi", 20));
		Employee1 e=new Employee1("Ananad", 40);
		list.add(e);
		list.add(new Employee1("Nayan", 35));
		list.remove(new Employee1("Ananad", 40));
		
		Collections.sort(list,(e1,e2)->{
			Integer value= e1.getName().compareTo(e2.getName());
			if(value==0) {
				if(e1.getAge()>e2.getAge())
					return 1;
				else if(e1.getAge()<e2.getAge())
					return -1;
				else
					return 0;
			}
			return value;
		});
		
		list.forEach(System.out::println);
	}

}
