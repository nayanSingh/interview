package java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TestSum {
	static List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
	
	public static void main(String[] args) {
		// Sum Method 1
		int sum1 = list.stream().collect(Collectors.summingInt(Integer::intValue));
        System.out.println(sum1);
        //Sum Method 2
       int sum2= IntStream.range(1, 6).sum();
       System.out.println(sum2);
       //Sum Method 3
       Integer sum3 = list.stream().reduce(0,(i1,i2)->i1+i2);
       System.out.println(sum3);
       
       Integer pSum = list.parallelStream().collect(Collectors.summingInt(Integer::intValue));
       System.out.println(pSum);
       
	}
}
