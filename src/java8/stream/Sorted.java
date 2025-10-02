package java8.stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Sorted {
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(10,8,9,3,5,1,6,2,4,7);
		System.out.println(list);
//		Collections.sort(list);
//		System.out.println(list);
		List<Integer> sortedList = list.stream().sorted((i1,i2)->(i1>i2)?-1:(i1<i2)?1:0).collect(Collectors.toList());
		System.out.println(sortedList);
		
		List<Integer> newSortedList = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(newSortedList);
	}

}
