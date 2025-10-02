package collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Student2{
	String name;
	int age;

	public Student2(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	public String toString() {
		return name+" "+age;
	}
	
	 public boolean equals(Object obj) {
	        if(obj instanceof Student2) {
	            Student2 stud = (Student2)obj;
	            if(this.name.equals(stud.name) && this.age == stud.age) {
	                return true;
	            }
	        }
	        return false;
	    }

}

public class TestArrayListRemove {

	public static void main(String[] args) {
		
		 List<Student2> students = new ArrayList<>();
         students.add(new Student2("James", 25));
         students.add(new Student2("James", 27));
         students.add(new Student2("James", 25));
         students.add(new Student2("James", 25));
//         students.add(0, new Student2("James1", 25));
//         students.add(0, new Student2("James1", 26));
 
         System.out.println(students.remove(new Student2("James", 25)));
         System.out.println(students.remove(new Student2("James", 25)));
         System.out.println(students.removeIf(s->s.age==25));
// 
         for(Student2 stud : students) {
             System.out.println(stud);
         }
	}

}
