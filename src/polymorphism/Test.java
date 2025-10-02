package polymorphism;

public class Test {
	
	public void m1(int i){
		System.out.println(i);
	}
	public void m1(float f){
		System.out.println(f);
	}
	public static void main(String[] args) {
		Test t=new Test();
		t.m1(5);
		t.m1(10.5f);
		t.m1('a');
		//t. m1(10.5); // no type .l double to float
	}
}
