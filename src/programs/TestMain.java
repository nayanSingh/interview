package programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestMain {
	
	public static void main(String[] args) {
		List<String> strList=Arrays.asList("abc","jjj","kkk","jjj");
		List<String> queries=Arrays.asList("abc","bbb","jjj");
		System.out.println(matchingStrings(strList, queries));
	}
	
public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {
        
  Map<String, List<String>> map = stringList.stream().collect(Collectors.groupingBy(e->e));
        List<Integer> result=new ArrayList<>();
        for (String query : queries) {
            result.add(map.get(query)!=null?map.get(query).size():0);
        }
        return result;
    }

}
