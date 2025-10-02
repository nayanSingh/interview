package companyProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Walmart {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3 };
		/// [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
		// [1],[1,2],[1,2,3],[2],[2,3][3]
		List<int[]> list = new ArrayList<int[]>();
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				int[] arr1 = new int[arr.length - i];
				int count = 0;
				for (int k = i; k <= j; k++) {
					System.out.print(arr[k] + " ");
					arr1[count] = arr[k];
					count++;
				}
				System.out.println();
				list.add(arr1);
			}
		}
		list.stream().forEach(suba->{
			Arrays.stream(suba).forEach(e->{
				System.out.print(e+" ");
				}
			);
			System.out.println();
		});
	}

}
