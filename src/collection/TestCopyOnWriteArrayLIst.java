package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCopyOnWriteArrayLIst {
	
	public static void main(String[] args) {
		 List<String> a = new ArrayList<String>();
	     a.add("Manish");
	     a.add("Karan");
	     a.add("Piyush");
	     a.add("Pankaj");
	     a.add("Amit");
	     a.add("Akash");
	     Collections.synchronizedList(a);
	     Iterator<String> iterator = a.iterator();
	     while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	     
	     CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
	     copyOnWriteArrayList.add("Nayan");
	     System.out.println(copyOnWriteArrayList);
	     
	     
	}

}
