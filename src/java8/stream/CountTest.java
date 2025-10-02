package java8.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CountTest {
	public static void main(String[] args) {
		
		List<String> l=new ArrayList<String>();
		l.add("bahubali");
		l.add("Singham");
		l.add("Tejaa");
		l.add("Chaturvedi");
		l.add("Annakundda");
		long count = l.stream().count();
		System.out.println(count);
		
		Long count1 = l.stream().collect(Collectors.counting());
		System.out.println(count1);
		
	}

}
