package collection;

import java.util.Iterator;
//Java program to illustrate
//Fail-Safe Iterator which
//does not create separate copy
import java.util.concurrent.ConcurrentHashMap;

public class FailSafeItr {
	public static void main(String[] args) {

		// Creating a ConcurrentHashMap
		ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<String, Integer>();

		map.put("ONE", 1);
		map.put("TWO", 2);
		map.put("THREE", 3);
		map.put("FOUR", 4);

		// Getting an Iterator from map
		Iterator it = map.keySet().iterator();
		int i = 0;
		while (it.hasNext()) {
			String key = (String) it.next();
			System.out.println(key + " : " + map.get(key));
			// This will reflect in iterator.
			// Hence, it has not created separate copy
			//System.out.println("SEVEN"+i);
			String str="SEVEN"+i;
			map.put(str, 7);
		
			//
			
			map.put("Eight"+i, 8);
			i++;
		}
		System.out.println(map);
	}
}
