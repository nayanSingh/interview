package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafe {

	public static void main(String[] args) {
		List<Integer> list = new CopyOnWriteArrayList<Integer>(new Integer[] { 1, 3, 5, 6, 2, 4 });
		//List<Integer> list = new ArrayList<Integer>() ;
	   // Collections.addAll(list, 1,3,4,5,6,7);
		System.out.println(list);
		Iterator<Integer> i=list.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
			 // This will not print,
            // hence it has created separate copy
			list.add(10);
			//i.remove();
		}
		System.out.println(list);
	}

}
