package companyProgram;

import java.util.HashMap;
import java.util.Map;

public class Tavant3 {
	
	
	public static void main(String[] args) {
		
		String s="Nayan Singh";
		
		String []arr =s.split("");
		Map<String, Integer> map =new HashMap<String, Integer>();
		for(int i=0;i<arr.length;i++) {
			Integer value=map.get(arr[i].toUpperCase());
			if(value==null)
				map.put(arr[i].toUpperCase(), 1);
			else
				map.put(arr[i].toUpperCase(), value+1);
			
		}
		
		map.entrySet().stream().forEach(e->System.out.println(e.getKey()+": "+e.getValue()));
		
	}
}

