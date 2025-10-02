package polymorphism;

import java.io.FileNotFoundException;

public class Sub extends Super {
	public  void print()  {
		System.out.println("Print SubClass");
	}
	
//	public Super get(){
//		return this;
//	}

	public static void main(String arg[]) throws FileNotFoundException {
		
		Super p = new Sub();
		p.hashCode();
		p.print();
	}

}
