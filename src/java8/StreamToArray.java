package java8;

import java.util.Arrays;
import java.util.List;

public class StreamToArray {
	public static void main(String[] args) {
		List<Integer> asList = Arrays.asList(1,4,21,44,6,3);
		Integer[] intArray=asList.stream().toArray(Integer[]::new);
		for(int value:intArray) {
			System.out.println(value);
		}
	}

}
