package collection.comprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		List<Student> list = new ArrayList<Student>();
		list.add(new Student("Nayan", 27));
		list.add(new Student("Ravi", 28));
		list.add(new Student("Pankaj", 24));
		
        System.out.println("//// Sort By Name");
		Collections.sort(list, new SortByName());
		Iterator<Student> i = list.iterator();
		while (i.hasNext()) {
			Student s = (Student) i.next();
			System.out.println(s.getName() + ": " + s.getAge());
		}
		System.out.println("//// Sort By Age");
		//1st Method:
		//Collections.sort(list, new SortByAge());
		//OR 2nd Method:
		Collections.sort(list, (s1,s2)->(s1.getAge()==s2.getAge())?0:((s1.getAge()>s2.getAge())?1:-1));
		//OR 3rd Method:
		//list =list.stream().sorted((s1,s2)->(s1.getAge()==s2.getAge())?0:((s1.getAge()>s2.getAge())?1:-1)).collect(Collectors.toList());
		
		Iterator<Student> j = list.iterator();
		while (j.hasNext()) {
			
			Student s = (Student) j.next();
			System.out.println(s.getName() + ": " + s.getAge());
		}
		
		
		
		//By Anonymous
		/*
		 * Collections.sort(list, new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) { return
		 * o1.getName().compareTo(o2.getName()); } });
		 * System.out.println("////////////////////"); list.forEach(student->{
		 * System.out.println(student.getName()+": "+student.getAge()); });
		 * Collections.sort(list,(o1,o2)->{ return o1.getName().compareTo(o2.getName());
		 * });
		 */
		
	}

}
