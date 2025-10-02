package companyProgram;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Solulver_MissingNumber {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 11);
		//// Method1
		int temp = list.get(0);
		for (int i = 1; i < list.size(); i++) {
			if (list.get(i) == temp + 1) {
				temp = list.get(i);
			} else
				System.out.println("Missing number is:" + (temp + 1));
		}

		//// Method 2
		int sum = list.stream().collect(Collectors.summingInt(Integer::intValue));
		int naturalSum = IntStream.range(1, 12).sum();
		System.out.println("Missing number is:" + (naturalSum - sum));

	}
}
