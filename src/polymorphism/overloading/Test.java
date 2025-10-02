package polymorphism.overloading;

public class Test {

	// Parent call will be after child
	public void m1(Object o) {
		System.out.println("I am Object");
	}

	
	// Child
	public void m1(String s) {
		System.out.println("I am String");
	}

	//Child
	public void m1(Integer s) {
		System.out.println("I am Integer");
	}

	/*
	 * public void m1(int s) { System.out.println("I am String"); }
	 */

	//////////////////
	public void m2(int a, float b) {
		System.out.println("int float");
	}

	public void m2(float a, int b) {
		System.out.println("float int");
	}

	public static void main(String[] args) {
		Test t = new Test();
		// t.m1(null);
		// t.m2(1, 2);//Compile time error because overloading method checked at
		// the time of compilation
	}

}
