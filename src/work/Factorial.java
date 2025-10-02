package work;
import java.util.*;
import java.util.function.Predicate;
public class Factorial {

	public static void main(String[] args) {
	System.out.println("Enter any number");
	Scanner s=new Scanner(System.in);
	int num=s.nextInt();
	Predicate<Integer> p=i->i%2==0;
	System.out.println(p.test(5));
	System.out.println(p.test(2222));
	System.out.println(p.test(234324));
	}
	


}
