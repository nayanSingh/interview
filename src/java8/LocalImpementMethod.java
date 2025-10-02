package java8;

public class LocalImpementMethod {

	public static void main(String[] args) {
		A a = (int b) ->(b+1);
		System.out.println(a.foo(2));
	}
}
