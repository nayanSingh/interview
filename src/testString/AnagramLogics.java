package testString;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class AnagramLogics {

	public static void main(String[] args) {
		String s1 = "abd";
		String s2 = "abdd";
//		Map<String, Long> map1 = Arrays.asList(s1.split("")).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//		Map<String, Long> map2 = Arrays.asList(s2.split("")).stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
//		long count = map1.entrySet().stream().filter(e->map2.get(e.getKey())==e.getValue()).count();
//		if(count==s1.length())
//			System.out.println("Anagram");
//		else
//			System.out.println("Not Anagram");

		/// Method 2 By Sort And Retain All
		List<String> list1 = Arrays.asList(s1.split(""));
		List<String> list2 = Arrays.asList(s2.split(""));
		System.out.println(list1);
		System.out.println(list2);
		CopyOnWriteArrayList<String> list11 = new CopyOnWriteArrayList<>(list1);
		boolean anagram=true;
		if (s1.length() == s2.length() && !list11.retainAll(list2)) {
			Collections.sort(list11);
			Collections.sort(list2);
		   for(int i=0;i<list11.size();i++) {
			  if(!list11.get(i).equals(list2.get(i))){
				  anagram=false;
			  }
		   }
		   if(anagram)
			   System.out.println("Anagram");
		   else
			   System.out.println("Not Anagram");
		}
		System.out.println(list11);
		System.out.println(list2);

	}
}
