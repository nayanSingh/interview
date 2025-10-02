package testStaticKeyword;

public class Test {

	static {
		System.out.println("Static block called");
	}

	public static void main(String[] args) {
		System.out.println("Main Method");
	}

}
