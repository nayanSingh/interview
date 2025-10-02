package programs;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Without collection api
public class RemoveDuplicate {

	public static void main(String[] args) {
		Integer[] ar = { 101, 104, 106, 102, 101, 103, 104 };
		    
//		//Java 8
//		    Stream<Integer> list=Stream.of(ar);
//            System.out.println( list.distinct().collect(Collectors.toList()));
            
            
		Integer [] ar1 = new Integer[ar.length];
		int count=0;
		for (int i = 0; i < ar.length; i++) {
			boolean add = true;
			for (int j = 0; j < ar1.length; j++) {
				if (ar[i] == ar1[j]) {
					add = false;
					break;
				}
			}
			if(add){
				ar1[count]=ar[i];
				count ++;
			}
		}
		System.out.println(Arrays.toString(ar1));
	}
	

}
