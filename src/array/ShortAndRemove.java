package array;

public class ShortAndRemove {

	public static void main(String arg[]) {
		int[] array = { 6, 4, 2, 1, 3, 5 };
		for (int i = 0; i < array.length - 1; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] >= array[j]) {
					int temp = array[i];
					array[i] = array[j];
					array[j] = temp;

				}
			}
			System.out.println();
			for (int k = 0; k < array.length; k++) {
				System.out.print(array[k]);
			}
			System.out.println();

		}
		int[] array2 = new int[array.length - 1];
		for (int i = 0; i < array.length -1; i++) {
			array2[i] = array[i];
			// System.out.println(array[i]);
		}
		for (int i = 0; i < array2.length; i++) {

			System.out.println(array2[i]);
		}
	}
}
