package java8;

import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TestJava8 {
	
	public static void main(String[] args) {
		Map<String, Integer> map=new HashMap<String, Integer>();
		map.put("F", 6);
		map.put("E", 5);
		map.put("B", 2);
		map.put("D", 4);
		map.put("A", 1);
		map.put("C", 3);
		
		Collections.synchronizedMap(map);
		
		LinkedHashMap<String, Integer> sortedMap = map.entrySet().stream().sorted(Entry.comparingByValue()).collect(Collectors.toMap(Entry::getKey, Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
		System.out.println(sortedMap);
		
	  new Hashtable<K, V>()
	  new ConcurrentHashMap<K, V>()
		
		
		
	}

}
