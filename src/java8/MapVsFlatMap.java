package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapVsFlatMap {
	
	
	public static void main(String[] args) {
		
	
	List<Integer> list=Arrays.asList(4,6,1,9,3,4,7,6,3);
	
	List<String> list1=list.stream().map(i->i.toString()).collect(Collectors.toList());
	System.out.println(list1);
	
	List<Student> students=Arrays.asList(new Student(Arrays.asList("56466566","6546566546")),new Student(Arrays.asList("564646566","6542323266546")));
	List<List<String>> mNumbers=students.stream().map(s->s.getMobileNumbers()).collect(Collectors.toList());
	System.out.println(mNumbers);
	
	List<String> moboleNumbers=students.stream().flatMap(s->s.getMobileNumbers().stream()).collect(Collectors.toList());
	System.out.println(moboleNumbers);
	
	}

}
