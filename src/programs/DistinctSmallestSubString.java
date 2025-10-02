package programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

//Given a string, find the smallest window length with all distinct characters of 
//the given string. For eg. str = “aabcbcdbca”, then the result would be 4 as 
//of the smallest window will be “dbca” .
public class DistinctSmallestSubString {
  public static void main(String[] args) {
	  String str = "aabcbcdbca"; 
      System.out.println("Smallest window containing all distinct"+ 
              " characters is: "+ findSubString(str)) ; 
}

private static String findSubString(String str) {
	String [] arr=str.split("");
    List<String> list = Arrays.asList(arr);
    Map<String, Long> map = list.stream().collect(Collectors.groupingBy(e->e,Collectors.counting()));
	List<String> subStrList=new ArrayList<String>();
	int totalChar=map.size();
    for(int i=0;i<arr.length;i++) {
    	String subStr="";
    	Set<String> set=new HashSet<String>();
    	for(int j=i;j<arr.length;j++) {
    		if(set.size()<totalChar) {
    		subStr=subStr+arr[j];
    		set.add(arr[j]);
    		if(set.size()==totalChar) {
    			subStrList.add(subStr);
    			break;
    		}
    		
    		}
    	}
    }

	return subStrList.stream().min(Collections.reverseOrder()).get();
}
}
