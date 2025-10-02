package java8.stream;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class SortMap {
	public static void main(String[] args) {
		Map<String, Integer> map1 = new HashMap<String, Integer>();
		map1.put("Akshaya", 30);
		map1.put("Himanshu", 22);
		map1.put("Yash", 11);
		map1.put("Akash", 45);

		Map<String, Integer> sortedMapByKey = map1.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		map1.entrySet().stream().sorted(Map.Entry.comparingByKey()).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue, (e1,e2)->e1,LinkedHashMap::new));
		System.out.println(sortedMapByKey);// Sort by key Alphabet
		
		Map<String, Integer> sortedMapByKeyLength = map1.entrySet().stream().sorted((e1,e2)->e1.getKey().compareTo(e2.getKey()))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(sortedMapByKeyLength);// Sort by key Alphabet
		
		Map<String, Integer> sortedMapByValue = map1.entrySet().stream().sorted(Map.Entry.comparingByValue())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(sortedMapByValue);
		
		Map<String, Integer> sortedMapInReverse = map1.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByKey().reversed())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
        System.out.println(sortedMapInReverse);
		
		Map<String, Integer> sortedMapByKeyLength1 = map1.entrySet().stream().sorted((e1,e2)->e1.getKey().length()>e2.getKey().length()?1:(e1.getKey().length()<e2.getKey().length()?-1:0))
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
		System.out.println(sortedMapByKeyLength1);// Sort by key Length
		Map<String, Integer> mapData = map1.entrySet().stream().sorted(Comparator.comparingInt(e->e.getKey().length())).collect(Collectors.toMap(Entry::getKey, Entry::getValue));
		System.out.println(mapData);
        
    

	}

}
