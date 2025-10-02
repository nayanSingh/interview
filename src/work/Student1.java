package work;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Student1 {

	private int age;

	private String name;

	private int marks;

	public Student1(int age, String name, int marks) {

		this.age = age;

		this.name = name;

		this.marks = marks;

	}

	public int getAge() {

		return age;

	}

	public String getName() {

		return name;

	}

	public int getMarks() {

		return marks;

	}
	
	

	@Override
	public String toString() {
		return "Student1 [name=" + name + ", marks=" + marks + "]";
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public static void main(String args[]) {

		List<Student1> studentList = new ArrayList<>();

		List<Student1> sortedList = new ArrayList<>();

		System.out.println(studentList);

		studentList.add(new Student1(12, "Adam", 90));

		studentList.add(new Student1(12, "Peter", 80));

		studentList.add(new Student1(12, "Stella", 92));

		studentList.add(new Student1(12, "Rachel", 95));
		
		studentList.add(new Student1(13, "Rachel1", 95));

		sortedList = studentList.stream()

				.sorted(Comparator.comparing(Student1::getMarks).reversed().thenComparing(Student1::getAge))

				.collect(Collectors.toList());

		System.out.println(sortedList);

	}

}
