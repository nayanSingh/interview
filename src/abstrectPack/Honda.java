package abstrectPack;

public class Honda extends Bike {
	void run() {
		System.out.println("Run bike");
	}

	public static void main(String arg[]) {
		Bike b = new Honda();
		b.run();// Hide the implimentaion class Honda
		// Bike c=new Bike(); can not create instance of abstract class Bike
		Honda d = new Honda();
		d.run();// not Hide the implimentaion class Honda
	}

	@Override
	public void run1() {
		// TODO Auto-generated method stub

	}

}
