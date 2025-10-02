package java8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IterateMap {

	public static void main(String[] args) {
		Map<String, Integer> map=new HashMap<>();
		map.put("A", 1);
		map.put("B", 2);
		map.put("C", 3);
		map.put("C", 4);
		
		//With Lambdas
		map.forEach((k,v)->{
			System.out.println(k+": "+v);
		});
		
		//With Streem API
		map.entrySet().stream().forEach(entry->{
			System.out.println(entry.getKey()+": "+entry.getValue());
		});
		
		List<String> l=new ArrayList<>();
		Set<String>s=new HashSet<>();
	}
}
