package polymorphism;

public class Overloading {
	void display() {
		System.out.println("In display()");
	}

	int display(int a) {
		return a;
	}

	public static void main(String arg[]) {
		Overloading obj1 = new Overloading();
		obj1.display();
		System.out.println(obj1.display(1));

	}

}
