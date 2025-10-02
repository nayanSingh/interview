package java8.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MinMaxNumberTest {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(new Integer[] { 1, 3, 5, 2, 5, 27, 23, 41, 11 });
		System.out.println("Below are the list of number");
		System.out.println(list);

		/// Using ternary Operator
		Integer min = list.stream().min((i1, i2) -> i1 > i2 ? 1 : (i1 < i2 ? -1 : 0)).get();
		System.out.println("Min Using ternary Operator");
		System.out.println(min);

		Integer max = list.stream().max((i1, i2) -> i1 > i2 ? 1 : (i1 < i2 ? -1 : 0)).get();
		System.out.println("Max Using ternary Operator");
		System.out.println(max);

		/// Using Comparator Interface
		Integer min1 = list.stream().min(Comparator.comparingInt(Integer::valueOf)).get();
		System.out.println("Min Using Comparator Interface");
		System.out.println(min1);

		Integer max1 = list.stream().max(Comparator.comparingInt(Integer::valueOf)).get();
		System.out.println("Max Using Comparator Interface");
		System.out.println(max1);

	}

}
