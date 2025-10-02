package java8.stream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test {
	
	public static void main(String[] args) {
		 List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
		 long count = myList.stream().count();
		 System.out.println(count);
		 Integer sum = myList.stream().collect(Collectors.summingInt(Integer::intValue));
		 System.out.println(sum);
		 int sum1=IntStream.range(0, 5).sum();
		 System.out.println(sum1);
		 Integer collect = myList.stream().collect(Collectors.summingInt(i->i));
		 System.out.println(collect);
		 Integer sum3 = myList.stream().reduce(0,(i1,i2)->i1+i2);
		 System.out.println(sum3);
		 Integer sum4 = myList.parallelStream().reduce(0,Integer::sum);
		 System.out.println(sum4);
		 
	}

}
