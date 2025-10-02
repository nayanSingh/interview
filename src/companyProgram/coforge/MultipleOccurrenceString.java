package companyProgram.coforge;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//Multiple occurrences from string. Both stream approach and traditional approach
public class MultipleOccurrenceString {

	public static void main(String[] args) {
		String str = "nayan kumar singh singh going to market nayan kumar market market market";
		//Java 8 stream Approach
		List<String> list = Arrays.asList(str.split(" "));
		System.out.println(list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));

		//Traditional Approach
		String[] arr = str.split(" ");
		Map<String, Integer>map=new HashMap<String, Integer>();
//		for(int i=0;i<arr.length;i++) {
//			Integer count=map.get(arr[i]);
//			if(map.putIfAbsent(str, count)!=null) {
//				map.put(arr[i], 1);
//			}else {
//				map.put(arr[i], count+1);
//			}
//		}
		for(int i=0;i<arr.length;i++) {
			Integer count=map.putIfAbsent(arr[i], 1);
			if(count!=null) {
				map.put(arr[i], count+1);
			}
		}
		System.out.println(map);
	}

}
