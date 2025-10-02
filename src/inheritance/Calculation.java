package inheritance;

public class Calculation {
	public  int value = 1;// Calculation(){}
	int c;
	public  void move() {
		System.out.println("Calculation Class move");
	}

	public void show(int a, int b) {
		c = a / b;
		System.out.println("Calculation Class Show method called");
		System.out.println(c);
	}
}
