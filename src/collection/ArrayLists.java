package collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayLists {

	public static void main(String arg[]) {
		String str = null;
		List<String> a = new ArrayList<String>();
		a.add("Nayan");

		a.add(str);
		List<String> b = new ArrayList<String>();
		b.add("abc");
		b.add("abcd");
		b.add("abcde");
		b.add("abcdef");
		a.addAll(1, b);
		//a.add(1, "ratan");
		System.out.println(a);

		// Nayan ratan abc abcd abcde abcdef null

	}

}
