package java8.groupingBy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestStr {
	
	public static void main(String[] args) {
		String str="abcdffabcgdfgabc";
		String[] arr = str.split("abc");
//		for(int i=0;i<arr.length-2;i++) {
//			String subString="";
//			for(int j=i;j<i+3;j++) {
//				subString=subString+arr[j];
//			}
//			if(subString.equals("abc"))
//			System.out.println(subString);
//		}
		
		List<String> list = Arrays.asList(arr);
		System.out.println(list.size());
		Map<String, List<String>> collect = list.stream().collect(Collectors.groupingBy(e->"abc"));
		
		System.out.println(collect);
		
	}
	

}
