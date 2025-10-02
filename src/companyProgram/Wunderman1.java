package companyProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// from two list print common elements with O(n)
public class Wunderman1 {
	public static void main(String[] args) {
		// List<Integer>list1=Arrays.asList(1,2,3,5,8,9);
		List<Integer> list1 = new ArrayList<Integer>();
		list1.add(1);
		list1.add(5);
		list1.add(3);
		// List<Integer>list2= Arrays.asList(1,22,3,55,8,10);
		List<Integer> list2 = new ArrayList<Integer>();
		list2.add(1);
		list2.add(2);

		list2.retainAll(list1);
		System.out.println(list1);
		System.out.println(list2);

		//Method 2
		for (Integer i : list1) {
			if (list2.contains(i))
				System.out.println(i);
		}

	}

}
