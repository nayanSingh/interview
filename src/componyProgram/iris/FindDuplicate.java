package componyProgram.iris;
//Find duplicate String from list of String.Output should be duplicate=count( In map form)

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicate {
	public static void main(String[] args) {
		List<String> list=Stream.of("Nayan","Anand","Ravi","Nayan","Anand","Sanjay").toList();
		System.out.println(list);
		Map<String, Integer> map=new HashMap<String, Integer>();
		list.forEach(i->{
			Optional<Integer> value=Optional.ofNullable(map.get(i));
			if(value.isPresent()) 
				
				map.put(i, value.get()+1);
			else
				map.put(i, 1);
		});
		System.out.println(map);
		Map<String, Integer>map1=map.entrySet().stream().filter(e->e.getValue()==2).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		System.out.println(map1);
	}
	

}
