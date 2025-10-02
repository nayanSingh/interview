package java8;

import java.util.List;

public class Student {

	private String name;
	private Integer age;
	
	List<String> mobileNumbers;

	public Student() {

	}
	
	public Student(List<String> numbers) {
      this.mobileNumbers=numbers;
	}
	
	public Student(Person p) {
		this.name=p.getFirstName();
		this.age=p.getAge();

	}

	public Student(String name, Integer age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public List<String> getMobileNumbers() {
		return mobileNumbers;
	}

	public void setMobileNumbers(List<String> mobileNumbers) {
		this.mobileNumbers = mobileNumbers;
	}

}
