package collection.failfast;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

public class TestFailFastAndFailSafeMap {
	
	public static void main(String[] args) {
		HashMap<String,String> map=new HashMap<String,String>();
		map.put("a", "Abc");
		map.put("b", "aaaa");
		map.put("c", "cccc");
		map.put("d", "bbbbb");
		
//		Iterator<String> iterator = map.keySet().iterator();
//		while(iterator.hasNext()) {
//			String key=iterator.next();
//			System.out.println(key);
//			if(key.equals("c")) {
//				map.put("e", "eeeeee");// Exception
//				//iterator.remove();// No Exception
//			}
//		}
//		System.out.println(map);
		
		ConcurrentHashMap<String, String> copy = new ConcurrentHashMap<String,String>(map);
		Iterator<String> it=copy.keySet().iterator();
		while(it.hasNext()) {
			String key=it.next();
			System.out.println(key);
			if(key.equals("c"))
				copy.put("e", "eeeeee");
		}
	}

}
