package java8.groupingBy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//How to count each element/word from the String ArrayList in Java8?
public class TestGroupingBy {
	
	public static void main(String[] args) {
		
		 List<String> names = Arrays.asList("AA", "BB", "AA", "CC");
		 Map<String, Long> collect = names.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		 System.out.println(collect);
		 
	}

}
