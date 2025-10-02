package java8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class PredefiendFunInterfaces {
	
	public static void main(String[] args) {
		
		Function<String, Integer> fun=i->i.length();
		System.out.println(fun.apply("Nayan Kumar Singh"));
		
		Function<String, Integer> fun1=Refer::refer1;
		System.out.println(fun1.apply("Nayan Singh"));
		
		Consumer<String> con=i->System.out.println(i);
		con.accept("My Name Is Khan");
		
		Consumer<String> con1=System.out::println;
		con1.accept("My Name Is Nayan");
		
		Consumer<String> con2=Refer::new;
		con2.accept("My Name Is Nayan Singh");
		
		Predicate<Integer> pre=i->i%2==0;
		System.out.println(pre.test(100));
		
	}

}

class Refer{
	
	public Refer(String str) {
		System.out.println(str);
	}
	public static int refer1(String str) {
		return str.length();
	}
}
