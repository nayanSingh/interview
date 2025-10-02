package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class TestStream {

	public static void main(String[] args) {
		List<Person> persons = new ArrayList<>();

		persons.add(new Person("Nayan", null, 20));
		persons.add(new Person("Anand", null, 26));
		persons.add(new Person("Ravi", null, 24));
		persons.forEach(p -> p.setLastName("Singh"));
		persons.forEach(p -> {
			System.out.println(p.getFirstName()+": "+p.getLastName());
		});
		////////////////////

		Stream<Person> stream = persons.stream().filter(p -> p.getAge() > 20);
		System.out.println("////////////////");
		stream.forEachOrdered(p -> {
			System.out.println(p.getFirstName() + ":" + p.getAge());
		});

		
		///use of anonimous class
		Stream<Student> streamStudent = persons.stream().filter(p -> p.getAge() > 20)
				.map(new Function<Person, Student>() {
					@Override
					public Student apply(Person person) {
						return new Student(person);
					}
				});
		
		streamStudent.forEach(s->System.out.println(s.getName()));
		
		///Using lambda expression
		Stream<Student> streamStudent1 = persons.stream().filter(p -> p.getAge() > 20).map(person->new Student(person));
		streamStudent1.forEach(s->System.out.println(s.getName()+" :"+s.getAge()));
		
		///Use of method reference
				Stream<Student> streamStudent2 = persons.stream().filter(p -> p.getAge() > 20).map(Student::new);
				streamStudent2.forEach(s->System.out.println(s.getName()+" :"+s.getAge()));
		
				int age=18;
				Stream<Student> students = persons.stream()
		        .filter(p -> p.getAge() > age)
		        .map(Student::new);
		students.forEach(s->System.out.println(s.getName()));

	}

}
