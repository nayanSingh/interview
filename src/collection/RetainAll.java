package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RetainAll {
	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("A");
		list.add("B");
		list.add("C");

		List<String> list1 = new ArrayList<String>();
		list1.add("A");
		list1.add("B");
		//list.removeAll(list1);
		list.retainAll(list1);
		Iterator<String> i = list.iterator();
		while(i.hasNext()){
			System.out.println(i.next());
		}
	}

}
