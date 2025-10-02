package programs;

import java.util.Arrays;
import java.util.List;

public class MissingNumber {

	public static void main(String[] args) {
		Integer[] ar = { 2, 4, 1, 5, 6, 8, 9, 10 };

		List<Integer> list = Arrays.asList(ar);
		for (int i = 1; i <= 10; i++) {
			if (!list.contains(i)) {
                System.out.print(i+",");
			}
		}
		
		///without list
		System.out.println("Second Method");
		for(int i=1;i<=10;i++) {
			boolean miss=true;
			for(int j=0;j<ar.length;j++) {
				if(ar[j]==i) {
					miss=false;
					break;
				}
			}
			if(miss)
				System.out.print(i+",");
		}
	}
}
