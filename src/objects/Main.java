package objects;

public class Main {


	public static void main(String[] args) {
		Complex c1 = new Complex(10, 15);
		Complex c2 = new Complex(10, 15);
		Complex2 c3=new Complex2(10, 15);
		System.out.println(c1);
		System.out.println(c2);
		if (c1.equals(c3)) {
			System.out.println("Equal ");
		} else {
			System.out.println("Not Equal ");
		}
	}
	
	public void test() {
		System.out.println("Main Test");
	}


}
