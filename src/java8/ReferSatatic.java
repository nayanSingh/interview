package java8;

import java.util.function.BiFunction;

public class ReferSatatic {
	public static int add(int a,int b) {
		System.out.println("Add Method");
		return a+b;
	}

	public static void main(String[] args) {
		/*
		 * BiFunction<Integer, Integer, Integer> a = (x, y) -> x + y;
		 * System.out.println(a.apply(10, 20));
		 */

		BiFunction<Integer, Integer, Integer> a = ReferSatatic::add;
		System.out.println(a.apply(10, 20));
		ReferInterFace i=ReferSatatic::add;
		System.out.println(i.referMethod(40, 30));
	}
}
