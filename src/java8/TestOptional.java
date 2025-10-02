package java8;

import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

public class TestOptional {

	public static void main(String[] args) throws Exception {
//////Example 1		
//		OptionalInt min=Arrays.stream(new int [] {1,2,3,0,4,6}).min();
//		System.out.println(min.isPresent());
//		System.out.println(min.getAsInt());
	
//////Example 2
		String [] arr= new String [3];
		arr[0]="Nayan";
		Optional<String> op=Optional.ofNullable(arr[0]);
		System.out.println(op.orElse("Ratan"));
		System.out.println(op.orElseGet(()->{
			return "No Data Found";
		}));
		System.out.println(op.orElseThrow(()->{
			throw new NullPointerException();
		}));
		
		
//////Example 3
//		String str=op.map(i->i.toUpperCase()).orElse("Singh").toUpperCase();
//		System.out.println(str);
//		
//		//op.orElseThrow(Exception::new);
//		
//		op.ifPresentOrElse(System.out::println, ()->System.out.println("OK"));
		
		//Optional<Object> empty=Optional.empty();
//		Optional<Object> empty=Optional.of("Test");
//		System.out.println(empty);
//		System.out.println(empty.isPresent());
//		System.out.println(empty.isEmpty());
		
            String[] array=new String[10];
            String element= array[2];
            if(element!=null) {
            System.out.println(element.toLowerCase());
            }else {
            System.out.println("Element not found");
            } 	
	}
}
