package java8;

public class TestStaticMethod implements A {
	public static void main(String[] args) {
		A.show();
		
		TestStaticMethod t=new TestStaticMethod();
		t.show();
	}

	@Override
	public int foo(int a) {
		// TODO Auto-generated method stub
		return 0;
	}

	public void show() {
		System.out.println("Child Show");
	}
}
