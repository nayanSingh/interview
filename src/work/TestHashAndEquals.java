package work;

import java.util.HashMap;
import java.util.Map;

public class TestHashAndEquals {
	
	
	public static void main(String[] args) {
		
		Map<Student, String> map=new HashMap<Student, String>();
		Student s1=new Student("Nayan", 30);
		Student s2=new Student("Nayan", 30);
		System.out.println(s1.hashCode());
		System.out.println(s1);
		System.out.println(s2.hashCode());
		map.put(s1, "Nayan");
		map.put(s2, "Nayan Singh");
		System.out.println(map.size());
		System.out.println(map);
		Student s3=new Student("Nayan", 30);
		System.out.println(s3.hashCode());
		System.out.println(map.get(s1));
		
	}

}
