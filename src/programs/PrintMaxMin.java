package programs;

import java.util.Arrays;

public class PrintMaxMin {

	public static void main(String[] args) {

		int[] array = { 24, 56, 32, 67, 89, 11, 43, 44, 3232, 323, 36, 23, 33, 1 };
	//	Arrays.sort(array);
		System.out.println(Arrays.toString(array));
		for (int i = 1; i < array.length; i++) {
			for (int j = i; j > 0; j--) {
				if (array[j] < array[j - 1]) {
					int temp = array[j];
					array[j] = array[j - 1];
					array[j - 1] = temp;
				}
			}
		}
		for (int i = 0; i < array.length / 2; i++) {
			System.out.print(array[i] + "," + array[array.length - 1 - i] + ",");
		}

	}

}
