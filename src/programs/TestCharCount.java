package programs;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class TestCharCount {

	public static void main(String[] args) {
		String xyz = "aaabbaccdddd";

		Map<String, Integer> map = new HashMap<String, Integer>();

		for (int i = 0; i < xyz.length(); i++) {
			Integer value = map.get(String.valueOf(xyz.charAt(i)));
			if (value != null)
				map.put(String.valueOf(xyz.charAt(i)), value + 1);
			else
				map.put(String.valueOf(xyz.charAt(i)), 1);
		}

		for (Entry<String, Integer> entry : map.entrySet()) {
			System.out.println("Char:" + entry.getKey() + ":" + entry.getValue());
		}
		
		Map<String, Long> result = Arrays.asList(xyz.split("")).stream().collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(result);
	}
}
