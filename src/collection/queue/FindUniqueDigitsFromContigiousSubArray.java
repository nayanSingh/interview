package collection.queue;

import java.util.ArrayDeque;
import java.util.HashSet;

//You are given N integers. You need to find maximum number of unique integers
//among all the posible contigious subarray of size M.
public class FindUniqueDigitsFromContigiousSubArray {

	public static void main(String[] args) {
		int n = 6, m = 3;
		int arr[] = { 5, 3, 5, 2, 3, 2 };
		//int arr[] = { 5, 3, 5, 3, 3, 2 };
		HashSet<Integer> set = new HashSet<Integer>();
		ArrayDeque<Object> ad = new ArrayDeque<>();
		int max = 0;
		for (int i = 0; i < n; i++) {
			ad.add(arr[i]);
			set.add(arr[i]);
			if (ad.size() == m) {
				if (max < set.size()) {
					max = set.size();
				}
				Object removeFirst = ad.removeFirst();
				if(!ad.contains(removeFirst)) {
					set.remove(removeFirst);
				}
			}
		}
		System.out.println(max);
	}

}
