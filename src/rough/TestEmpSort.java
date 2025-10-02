package rough;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmpSort implements Comparable<TestEmpSort> {

	private String name;
	private int age;

	TestEmpSort(String name, int age) {
		this.name = name;
		this.age = age;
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
	public String toString() {
		return "TestEmpSort [name=" + name + ", age=" + age + "]";
	}

	@Override
	public int compareTo(TestEmpSort o) {
		   int value =this.getName().compareTo(o.getName());
		   if(value==0){
		      if(this.getAge()>o.getAge())
			  return 1;
			  else if(this.getAge()<o.getAge())
			  return -1;
		   }else
		   return value;
		return value;
	}

	public static void main(String[] args) {
		List<TestEmpSort> list = new ArrayList<TestEmpSort>();
		list.add(new TestEmpSort("Nayan", 21));
		list.add(new TestEmpSort("Krishna", 24));
		list.add(new TestEmpSort("Sandeep", 20));
		list.add(new TestEmpSort("Krishna", 30));
		list.add(new TestEmpSort("Babalu", 23));
	

		Collections.sort(list);

		list.forEach(System.out::println);

	}

}
