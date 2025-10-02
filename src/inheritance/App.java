package inheritance;

public class App {
	public static void main(String[] arg) {

		Calculation c = new My_Calculation();
		My_Calculation my = new My_Calculation();
		c.move();
		c.show(1, 1);
		my.show(2, 3);
		my.move();// Reusability of move method of parent class
	   System.out.println(c.value);
	   System.out.println(my.value);

	}
}
