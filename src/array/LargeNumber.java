package array;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LargeNumber {
	public static void main(String ar[]) {

		Integer arr[] = { 10, 2, 3, 8, 1, 0,11 };
		System.out.println(arr.length);
		int larg = arr[0];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1; j++) {
				if (larg <= arr[j + 1]) {
					System.out.println(arr[i]);
					System.out.println(arr[j + 1]);
					System.out.println("----------");
					larg = arr[j + 1];
				}

			}

		}
		System.out.println(larg);
		List<Integer> list = Arrays.asList(arr);
		System.out.println(list);
		int max = list.stream().max((i1, i2) -> (i1 > i2) ? 1 : (i1 < i2) ? -1 : 0).get();
		List<Integer> sortedList = list.stream().sorted((i1, i2) -> (i1 > i2) ? 1 : (i1 < i2) ? -1 : 0)
				.collect(Collectors.toList());
		System.out.println(sortedList);
		System.out.println(max);
	}
}
