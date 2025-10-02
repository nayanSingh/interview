package java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class TestMap1 {
	
	public static void main(String[] args) {
		Map<Integer, String>map=new HashMap<Integer, String>();
		map.put(1,"A");
		map.put(3,"C");
		map.put(7,"G");
		map.put(2,"B");
		map.put(5,"E");
		map.put(6,"F");
		map.put(4,"D");
		//map =map.entrySet().stream().sorted(Map.Entry.<Integer,String>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)->e1, LinkedHashMap::new));
	System.out.println(map);
	List<Entry<Integer,String>> list=new ArrayList<>(map.entrySet());
	Collections.sort(list,new Comparator<Map.Entry<Integer, String>>() {
		@Override
		public int compare(Entry<Integer, String> o1, Entry<Integer, String> o2) {
			return -o1.getValue().compareTo(o2.getValue());
		}
		
	});
	for(Entry<Integer, String> entry: list) {
		System.out.println(entry.getKey()+" : "+entry.getValue());
	}
	System.out.println("**** Java 8*************");
	map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(e->System.out.println(e.getKey()+" : "+e.getValue()));
	}
	
	

}
