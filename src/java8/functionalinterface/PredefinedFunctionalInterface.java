package java8.functionalinterface;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import javax.print.DocFlavor.STRING;

class ReferanceClass {

	ReferanceClass(String text){
		System.out.println(text);
	}
	public static Integer method1(String str) {
		return str.length();
	}
}

public class PredefinedFunctionalInterface {
	public static void main(String[] args) {
		
		Function<String, Integer> fun1 = i -> i.length();
		System.out.println(fun1.apply("Nayan Kumar Singh"));

		Function<String, Integer> fun2 = ReferanceClass::method1;
		System.out.println(fun2.apply("Bhuwaneshwar"));
		
		Predicate<Integer> pred1=i->i%2==0;
		System.out.println(pred1.test(50));
		
		Consumer<String> con1=i->System.out.println(i);
		con1.accept("Print Text Value");
		
		Consumer<String> con2=ReferanceClass::new;
		con2.accept("Print Data");
		
		Consumer<String> con3=System.out::println;
		con3.accept("Fill Color");
		
		BiFunction<Integer, String, Boolean>bif=(e1,e2)->e1==e2.length();
		System.out.println(bif.apply(5, "Nayan"));
		
		BiConsumer<String, Integer> bic=(e1,e2)->System.out.println(e1+e2);
		bic.accept("Nayan ", 2);
		
		BiPredicate<String, String> bip=(e1,e2)->e1.equalsIgnoreCase(e2);
		System.out.println(bip.test("Nayan", "nayan"));

	}


}
