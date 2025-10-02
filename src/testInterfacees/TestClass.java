package testInterfacees;

public class TestClass implements Inter2, Inter1 {
	// int a = 4;

	public int display() {
		System.out.println("this method override from which Interface?");
		return 1;
	}

	public static void main(String arg[]) {
		String a = "a";
		Inter1 i1 = new TestClass();
		// i1.a=10;//Can not change
		System.out.println(Inter1.a);// By default interface fields are public
										// static final
		System.out.println(i1.a);
	}
}
