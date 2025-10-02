package collection.comprable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		List<Student> list = new ArrayList<>();
		list.add(new Student("Ravi", 25));
		list.add(new Student("Suresh", 26));
		list.add(new Student("Anand", 24));
//		List<Student> um=Collections.unmodifiableList(list);
//		um.add(new Student("A", 4));
		Collections.sort(list);
		//Collections.synchronizedList(list);
		
		Iterator<Student> i=list.iterator();
		//Collections.reverse(list);
		
		while(i.hasNext()){
			Student s=i.next();
			System.out.println(s.getName()+": "+s.getAge());
		}
		
		///// Java *
		
	}
}
