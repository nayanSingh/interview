package componyProgram.iris;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Sort1 {
	
	public static void main(String[] args) {
		List<String> list=Arrays.asList("Nayan","Jegadeesh","Anand","Ravi");
		
		System.out.println(list);
		
//		Collections.sort(list,new Comparator<String>() {
//
//			@Override
//			public int compare(String o1, String o2) {
//				return o1.compareTo(o2);
//			}
//		});
		System.out.println(list);
		
		Collections.sort(list,(i1,i2)->i1.compareTo(i2));
		System.out.println(list);
		
		Collections.sort(list,(i1,i2)->-i1.compareTo(i2));
		System.out.println(list);
	}

}
