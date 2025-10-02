package dataStructure.sort;

public class BubbleSort {

	public static void main(String[] args) {

		int[] arr = { 6, 16, 5, 8, 15 };
		int n = arr.length;
		System.out.println("Input");
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + ",");
		}
		for (int i = 0; i < n - 1; i++) {
//			

			int swapCount = 0;
			for (int j = 0; j < n - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapCount++;
				}

//				if (swapCount > 0) {
//					System.out.println();
//					for (int k = 0; k < n; k++) {
//						System.out.print(arr[k] + ",");
//					}
//				}
			}
			if (swapCount == 0)
				break;

		}
		System.out.println();
		System.out.println("Output");
		for (int i = 0; i < n; i++) {
			System.out.print(arr[i] + ",");
		}

	}

}
