package companyProgram;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class JeeMedia {
	
	public static void main(String[] args) {
		List<Map<Integer, String>> list = new ArrayList<Map<Integer, String>>();
		Map<Integer, String> map1 = new HashMap<>();
		Map<Integer, String> map2 = new HashMap<>();
		Map<Integer, String> map3 = new HashMap<>();

		map1.put(1,"HP Laptop");
		map2.put(3,"Keyboard");
		map3.put(2,"Dell Mouse");
		

		//Adding Products
		list.add(map1);
		list.add(map2);
		list.add(map3);
		

	
	//list.stream().sorted((m1,m2)->(m1.entrySet()..getValue()>m2.EntrySet()[0].getValue())?1:(m1.EntrySet()[0].getValue()>m2.EntrySet()[0].getValue())?-1:0).collect(Collectors.toList());
	//list=list.stream().map(m->m.entrySet().stream().sorted((Map.Entry.<Integer, String>comparingByKey())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new))).collect(Collectors.toList());
	list=list.stream().map(m->m.entrySet().stream().sorted((Map.Entry.<Integer, String>comparingByKey())).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new))).collect(Collectors.toList());
		
	//	list.stream().sorted((m1,m2)->(m1.entrySet().stream()..getValue()>m2.EntrySet()[0].getValue())?1:(m1.EntrySet()[0].getValue()>m2.EntrySet()[0].getValue())?-1:0).collect(Collectors.toList());
	System.out.println(list);
	}

}

