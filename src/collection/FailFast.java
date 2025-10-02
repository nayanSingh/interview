package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class FailFast {

	public static void main(String[] args) {
		Map<String, String> map = new HashMap<String, String>();
		map.put("A", "Anup");
		map.put("B", "Imran");
		map.put("C", "Ravi");
		map.put("D", "Anand");

		System.out.println(map);

		Iterator i = map.keySet().iterator();

		while (i.hasNext()) {
			System.out.println(map.get(i.next()));
			map.put("H", "New");// Modification in collection
			//i.remove();

		}
		System.out.println(map);
	}
}