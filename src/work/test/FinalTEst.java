package work.test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FinalTEst {

	
	public static void main(String[] args) {
		String str = "aaabbaacdddaaeefg"; 
		//output = ""a7b2c1d2f2f1g1"""
		String [] arr=str.split("");
		Stream<String> stream = Arrays.stream(arr);
		Map<String, Long> map = stream.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		String output="";
		for(Map.Entry<String, Long> entry:map.entrySet()) {
			output=output+entry.getKey()+entry.getValue();
		}
		System.out.println(output);
		
		Map<String, Integer> map1=new HashMap<String, Integer>();
		for(int i=0;i<arr.length;i++) {
			Integer value=map1.get(arr[i]);
			if(value==null)
				map1.put(arr[i], 1);
			else {
				value=value+1;
				map1.put(arr[i], value);
			}
		}
		String output1="";
		for(Map.Entry<String, Integer> entry:map1.entrySet()) {
			output1=output1+entry.getKey()+entry.getValue();
		}
		System.out.println(output1);

	}
}
