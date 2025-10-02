package work;

public class A {
	
	public static int a=10;
	protected int b=20;
	private int c=30;
	int d=40;
	
//	public A() {
//		System.out.println("A C");// TODO Auto-generated constructor stub
//	}
//	
//	public void show(){
//		System.out.println("Parent");
//	}
	
	public static void main(String[] args) {
		A obj=new A();
		System.out.println(a);
		System.out.println(obj.b);
		System.out.println(obj.c);
		System.out.println(obj.d);
	}

}
