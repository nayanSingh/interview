package rough;

import java.lang.reflect.Array;
import java.util.*;

public class CollectionTest {
	public static void main(String arg[]) {
		/*
		 * List b = new ArrayLists(); b.add("Nayan"); b.add("Anand");
		 * b.add("Nitish"); List a = new ArrayLists(); a.add("Nayan");
		 * a.add("Anand"); a.add("Nitish"); a.add("aashish"); a.add(0,
		 * "Animesh"); a.add(3, "Ranjeet"); a.addAll(b); System.out.println(a);
		 * String s = a.get(2).toString(); System.out.println(s); for (Object o
		 * : a) System.out.println(o); Collections.sort(a);
		 * System.out.println(a); for (int index = 0; index <= a.size() - 1;
		 * index++) { System.out.println(a.get(index)); } Iterator i =
		 * a.iterator(); while (i.hasNext()) { System.out.println(i.next()); }
		 * Object arr[] = a.toArray(); for (int j = 0; j <= arr.length - 1; j++)
		 * { System.out.println(a.get(j));
		 * 
		 * } a.remove(1); System.out.println(a); a.clear(); if(a.isEmpty())
		 * System.out.println("Your List Is empty");
		 */

		// /////////////////////////////////
		List<String> genList = new ArrayList<String>();
		genList.add("Nayan");
		genList.add("Anand");
		genList.add("Nitish");
		genList.add("aashish");
		genList.add(0, "Animesh");
		genList.add(3, "Ranjeet");
		genList.add("Nayan");
		System.out.println(genList);
		String s = genList.get(2);
		System.out.println(s);
		for (String a : genList) {
			System.out.println(a);
		}
		Iterator<String> i = genList.iterator();
		while (i.hasNext()) {
			//i.remove();
			System.out.println("Iterator:-" + i.next());
			System.out.println(i.hashCode());
			
			i.remove();
			break;
			

		}
		System.out.println(genList.contains("Nayan"));
	List<String> c=new ArrayList<String>();
	c.add("Nayan");
	c.add("Ranjeet");
	System.out.println(genList.containsAll(c));
	System.out.println(genList.getClass());
	System.out.println(genList.lastIndexOf("Nayan"));
	System.out.println(genList.indexOf("Nayan"));
	//System.out.println(genList.removeAll(c));
	System.out.println(genList.retainAll(c));
	System.out.println(genList.set(0, "Ratan"));
	System.err.println(genList.subList(0, 3));
	System.out.println(genList.c);
		
		
		System.out.println(genList);

	}
}
