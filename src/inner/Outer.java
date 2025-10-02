package inner;

public class Outer {
	
	public static class Inner{
		void display(){
			System.out.println("I am in inner class method");
		}
		public static void main(String[] args) {
			System.out.println();
		}
	}
	
	private void  show(){
		Inner inner=new Inner();
		inner.display();
		System.out.println("I am in outer class method");
	}
	
/*	public static void main(String[] args) {
		Outer outer=new Outer();
		outer.show();
		Inner inner=new Inner();
		inner.display();
	}*/

}
