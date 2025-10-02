package java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestComprator {
	public static void main(String[] args) {
		List<Student> list=new ArrayList<Student>();
		list.add(new Student("Nayan", 20));
		list.add(new Student("Ravi", null));
		list.add(new Student("Anand", 30));
		
	/*	Collections.sort(list,new Comparator<Student>() {
			@Override
			public int compare(Student o1, Student o2) {
				return o1.getAge()>o2.getAge()?1:( o1.getAge()<o2.getAge()?-1:0);
			}
		});*/
		
		Comparator<Student> c=(o1,o2)->o1.getAge()>o2.getAge()?1:( o1.getAge()<o2.getAge()?-1:0);
		Collections.sort(list,c);
		
		list.forEach(l->System.out.println(l.getName()+": "+l.getAge()));
		
	}

}
