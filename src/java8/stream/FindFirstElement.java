package java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstElement {
	
	public static void main(String[] args) {
		 List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
		 myList.stream().findFirst().ifPresent(System.out::println);
		 Optional<Integer> findAny = myList.stream().findAny();
		 if(findAny.isPresent())
			 System.out.println(findAny.get());
		 
	}

}
