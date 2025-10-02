package collection;


// LinkedList with Generic
// Ankur Akash Amit Piyush Aayush Manish Karan Pankaj Anand
// Piyush Aayush Manish Karan
import java.util.Collections;
import java.util.LinkedList;

class LListG {
	public static void main(String aa[]) {
		LinkedList<String> a = new LinkedList<String>();
		a.add("Manish");
		a.add("Karan");
		a.addFirst("Piyush");
		a.addLast("Pankaj");
		a.addFirst("Amit");
		a.add(2, "Aayush");
		a.addFirst("Akash");
		a.add("Anand");
		a.addFirst("Ankur");
		System.out.println(a);
		String s = a.get(2).toString(); // need to type casting
		System.out.println("3rd element is - " + s);
		a.remove(2);
		a.remove("Anand");
		a.removeFirst();
		a.removeLast();
		a.removeFirst();
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		// display with loop
		for (int i = 0; i < a.size(); i++)
			System.out.println(a.get(i));
		// display with for each loop
		for (Object o : a)
			System.out.println(o);
		a.clear();
		if (a.isEmpty())
			System.out.println("ur set is Empty");
	}
}