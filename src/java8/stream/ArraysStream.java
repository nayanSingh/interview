package java8.stream;

import java.util.Arrays;
import java.util.stream.Stream;

public class ArraysStream {
	
	public static void main(String[] args) {
		     String[] array = { "java", "cpp", "c", "python" }; 
	        Stream<String> myStream = Arrays.stream(array); 
	        myStream.forEach(str -> System.out.print(str + " ")); 
	}

}
