package java8.functionalinterface;

interface Interf1{
	String method1();
}
public class CustomFunctionalInterface {
	
	public static void main(String[] args) {
		Interf1 int1=()-> "abc";
		System.out.println(int1.method1());
	}

}
