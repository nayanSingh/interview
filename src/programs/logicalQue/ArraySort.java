package programs.logicalQue;

//Sort array and remove duplicate

public class ArraySort {
	public static void main(String arg[]) {

		int array[] = {4,4, 3, 5, 2, 1, 2 };
		int temp;
		// System.out.println(array.length);
		for (int i = 0; i < array.length; i++) {
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] > array[j]) {
					temp = array[i];
					array[i] = array[j];
					array[j] = temp;

				}

			}
		}
		int[] newList = new int[array.length];
		int index = 0;
		for (int i = 0; i < array.length; i++) {
			boolean flag = true;
			for (int j = i + 1; j < array.length; j++) {
				if (array[i] == array[j]) {
					flag = false;
					break;
				}
			}
			if (flag) {
				newList[index] = array[i];
				index++;
			}
		}
		for (int i = 0; i < index; i++) {
			System.out.print(newList[i]);
		}

	}

}
