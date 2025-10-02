package work.test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {
	
	public static void main(String[] args) {
		String str = "aaabbaacdddaaeefg" ;
		Map<String, Long> map = Stream.of(str.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		map.forEach((k,v)->{
			System.out.print(k+v);
		});
		
		String[] arr = str.split("");
		System.out.println(arr);
		Map<String, Integer> map1=new LinkedHashMap<>();
		for(String s:arr) {
			Integer value = map1.getOrDefault(s, 0);
			map1.put(s, value+1);
		}
		System.out.println();
		map1.forEach((k,v)->{
			System.out.print(k+v);
		});
		
	}

}
