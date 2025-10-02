package inheritance;

class My_Calculation extends Calculation {
	 public int value = 2;
	int c;

	/*
	 * public void move() { System.out.println("My_Calculation Move"); }
	 */

	public void show(int a, int b) {
		c = a / b;
		System.out.println("My Calculation Class Show method called");
		System.out.println(c);

	}

	public void myMethod() {
		c = super.value;
		try {
			super.show(1, 1);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}