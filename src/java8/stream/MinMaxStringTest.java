package java8.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MinMaxStringTest {
	
	public static void main(String[] args) {
		List<String> l=new ArrayList<String>();
		l.add("Bahubali");
		l.add("Singham");
		l.add("Tejaa");
		l.add("Chaturvediiii");
		l.add("Annakundda");
		// Min by alphabet
		String min = l.stream().min((i1,i2)->i1.compareTo(i2)).get();
		System.out.println(min);
		
		// Min by length
		String minValue = l.stream().min(Comparator.comparingInt(e->e.length())).get();
		System.out.println(minValue);
		
		// Max by alphabet
		String maxString=l.stream().max((i1,i2)->i1.compareTo(i2)).get();
		System.out.println(maxString);
		
		
		List<String> sortedList = l.stream().sorted().collect(Collectors.toList());
		System.out.println(sortedList);// Sort by alphabet
		
		List<String> sortedListByKeyLenght = l.stream().sorted((e1,e2)->(e1.length()>e2.length())?1:((e1.length()<e2.length())?-1:0)).collect(Collectors.toList());
		System.out.println(sortedListByKeyLenght);// Sort by length
		
		
	
	}

}
