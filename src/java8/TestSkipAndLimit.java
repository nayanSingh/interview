package java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestSkipAndLimit {
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(2,4,5,1,44,22,88,33);
		System.out.println(list);
		list=list.stream().filter(i->i>2).skip(3).limit(2).collect(Collectors.toList());
		System.out.println(list);
	}

}
