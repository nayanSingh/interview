package inner;

public class LocalInnerClass {

	public void disp() {
		int x = 100;
		System.out.println("public :-" + x);
		class Nayan {
			void poo() {
				System.out.println();
			}

		}
	}

	public static void main(String arg[]) {
		new LocalInnerClass().disp();
	}

}
