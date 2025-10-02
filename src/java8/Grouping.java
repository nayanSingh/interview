package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Grouping {
	
	public static void main(String[] args) {
		
		List<String> list=Arrays.asList("apple", "apple", "banana",
                "apple", "orange", "banana", "papaya");
		Map<String, List<String>> map=list.stream().collect(Collectors.groupingBy(word->word));
		System.out.println(map);
	}

}
