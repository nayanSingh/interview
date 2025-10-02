package dataStructure.search;

import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		Integer[] arr = { 10, 5, 11, 2, 7,18 };
		//{2,5,7,10,11}
		int s = 5;
		Arrays.sort(arr);
		System.out.println(arr[0]);
		int l = 0;
		int r = arr.length - 1;
		while (l <= r) {
			int m = (l + r) / 2;
			if(l==r) {
				System.out.println("Index of search elemet is :" + l);
				break;
			}else if (arr[m] == s) {
				System.out.println("Index of search elemet is :" + m);
				break;
			} else if (s>arr[m] )
				l = m + 1;
			else if (s<arr[m])
				r = m - 1;
		}
	}

}
