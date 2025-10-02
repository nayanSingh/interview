package polymorphism;

import java.io.IOException;

public class B extends A {

	@Override
	public void showName() throws IOException{
		System.out.println("In B");
	}

	//@Override   // can not override static method
	public static void test() {
		System.out.println("Test Static Method Of B");
	}

//	8.  Can you override static methods in java?
//			Answer:
//			No, you can not override static methods in java. 
//			Static methods belongs to class level not at object level.
//			You can create static method with same name in child class and
//			it won’t give you compilation error but it is called method hiding.
//			You won’t get overriding behaviour with it.

	public static void main(String[] args) throws IOException {
		B b = new B();
		b.showName();
		b.test();
		
		// Method hiding vs overriding
		A bb = new B();
		bb.showName();//get from class B Object( run time decide)
		bb.test();//  get from class A  
	}
}
