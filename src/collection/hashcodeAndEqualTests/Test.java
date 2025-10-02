package collection.hashcodeAndEqualTests;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Test {
	
	
	public static void main(String[] args) {
		Map<Student, String> map =new HashMap<Student, String>();
		Student s1=new Student("NAYAN", 20);
				System.out.println(s1.hashCode());
		map.put(s1, "Student1");
		Student s2=new Student("Test", 20);
		map.put(s2, "Student2");
		s1.setName("Test");
		
		for(Map.Entry<Student, String> entry:map.entrySet()){
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
		
		Student s3=new Student("Test", 20);
		System.out.println(map.get(s3));
		
		////////////
		//Hashtable<String, Integer> table=new Hashtable<>();
		HashMap<String, Integer> table=new HashMap<>();
		table.put("A", 1);
		Thread t1=new Thread(()->table.put("B", 1));
		t1.start();
		Thread t2=new Thread(()->table.put("B", 1));
		t2.start();
		Thread t3=new Thread(()->table.put("B", 1));
		t3.start();
		Thread t4=new Thread(()->table.put("C", 1));
		t4.start();
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(table);
		Map<String, Integer> synchronizedMap = Collections.synchronizedMap(table);
		System.out.println(synchronizedMap);
		
	}

}
