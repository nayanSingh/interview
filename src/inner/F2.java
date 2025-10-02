package inner;

class F {
	void disp() {
		System.out.println("I m the Boss");
	}
}

public class F2 extends F {
	void disp() {
		System.out.println("I m the Big Boss");
	}

	public static void main(String arg[]) {

		F2 o = new F2();
		o.disp();
	}
}
