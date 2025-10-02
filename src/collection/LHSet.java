package collection;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LHSet {

	public static void main(String[] args) {
		LinkedHashSet<String> a = new LinkedHashSet<String>();
		a.add("Karan");
		a.add("Manish");
		a.add("Karan");
		a.add("Piyush");
		a.add("Karan");
		a.add("Pankaj");
		a.add(null);
		
		a.add(null);
		
		
		Iterator<String> i=a.iterator();
		while (i.hasNext()) {
			System.out.println(i.next());
			
		}
	}

}
