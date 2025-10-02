package companyProgram.coforge;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DuplicateCharecter {

	public static void main(String[] args) {
		String s = "java is programing language";
		//System.out.println((char)103);

		Set<Character> set = new HashSet<Character>();
		Set<Character> setDChar = new HashSet<Character>();
		for (int i = 0; i < s.length(); i++) {
			if (Character.isLetterOrDigit(s.charAt(i))) {
				if (!set.add(s.charAt(i))) {
					setDChar.add(s.charAt(i));
				}
			}
		}
		//System.out.println(setDChar);
		
		
		Map<Character, Integer> map = new HashMap<>();
		for (int i = 0; i < s.length(); i++) {
			if (Character.isLetterOrDigit(s.charAt(i))) {
//				Integer value = map.getOrDefault(s.charAt(i), 0);
//				map.put(s.charAt(i), value + 1);
				
				map.merge(s.charAt(i), 1, Integer::sum);
			}
		}
		System.out.println(map);
		
		
		IntStream chars = s.chars();
		Map<Character, Long> collect = chars.mapToObj(i -> (char)i).filter(i->!i.toString().equals(" ")).collect(Collectors.groupingBy(i->i,Collectors.counting()));
		System.out.println(collect);

	}

}
