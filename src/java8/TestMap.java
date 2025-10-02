package java8;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class TestMap {

	public static void main(String[] args) {
		Map<String, Integer> map = new LinkedHashMap<String, Integer>();
		map.put("E", 50);
		map.put("D", 40);
		map.put("C", 30);
		map.put("A", 10);
		map.put("F", 60);
		map.put("B", 20);

		System.out.println(map);
		Map<String, Integer> sortedMap = map.entrySet().stream()
				.sorted((Map.Entry.<String, Integer>comparingByValue().reversed()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(sortedMap);

		// OR
		Map<String, Integer> sortedMap2 = map.entrySet().stream()
				.sorted(Entry.<String, Integer>comparingByValue().reversed()).filter(e -> e.getValue() > 20)
				.collect(Collectors.toMap(Entry::getKey, Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(sortedMap2);
		
		
		map.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue()).collect(Collectors.toMap(Entry::getKey,Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
	}

}
