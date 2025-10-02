package work;

import absstract.classes.Super;

public class B {
	
//	public B() {
//		System.out.println("B C");// TODO Auto-generated constructor stub
//	}
//	public void show() {
//		System.out.println("Child");
//	}
//	public static void main(String[] args) {
//		A a=new B();
//	      a.show();
//	}
	public static void main(String[] args) {
		A obj=new A();
		System.out.println(A.a);
		System.out.println(obj.b);
		System.out.println(obj.c);
		System.out.println(obj.d);
		//System.out.println(this.b);
		//System.out.println(super.b);
	}
}
