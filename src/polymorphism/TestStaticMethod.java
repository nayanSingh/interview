package polymorphism;

public class TestStaticMethod implements Interface1{
	
	public static void main(String[] args) {
		TestStaticMethod t=new TestStaticMethod();
		//t.show(); Not found because belong to Interface not in Class
		Interface1.show();
	}

}
