package java8;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class TestPredicate {
	public static void main(String[] args) {
		Predicate<Integer> p = i -> i % 2 == 0;
		System.out.println("4 is Even :" + p.test(4));
		System.out.println("5 is Even :" + p.test(5));
		BiPredicate<Integer, Integer> bp=(i,i1)->i==i1;
		System.out.println("Bi Predicate:"+bp.test(2, 2));
		System.out.println("Bi Predicate:"+bp.test(2, 3));
		
		
		//
		Function<Integer, Integer> f=i->i*i;
		System.out.println("Squar of 4 is :"
				+ ""+f.apply(4));
		
		Consumer<Integer> c=i->System.out.println("Double of "+i+"is:"+i*2);
		c.accept(2);
		
		
		
	}
}
