package collection.failfast;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestFailFastAndFailSafeList {

	public static void main(String[] args) {
//		ArrayList<Integer> list = new ArrayList<Integer>();
//		list.add(1);
//		list.add(2);
//		list.add(3);
//		list.add(4);
//		list.add(5);
//		list.add(6);
//		System.out.println(list);
//		Iterator<Integer> iterator = list.iterator();
//		while (iterator.hasNext()) {
//			Integer value = iterator.next();
//			if (value == 3) {
//				list.remove(3);// Throw Exception because in ArrayList remove method only increase (modCount++)
//								// and when next method will call that time (expectedModCount = modCount;)
//								// Mismatch
//				// iterator.remove();// No Exception because in itrator remove method
//				                     // maintained (expectedModCount = modCount;)
//				System.out.println(list);
//			}
//
//		}
//		System.out.println(list);
		
		CopyOnWriteArrayList<Integer> copyList = new CopyOnWriteArrayList<>();
		copyList.add(1);// For checking Add Method
		copyList.add(2);
		copyList.add(3);
		copyList.add(4);
		copyList.add(5);
		copyList.add(6);
		System.out.println(copyList);
		
		Iterator<Integer> iterator = copyList.iterator();
		while (iterator.hasNext()) {
			Integer value = iterator.next();
			if (value == 3) {
				copyList.remove(3);
				// iterator.remove();
				//System.out.println(copyList);
			}

		}

	}

}
