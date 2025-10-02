package java8;

public class InterfTest implements Interf2,Interf1{

	@Override
	public void run() {
		System.out.println("Main Run");
		
	}
	
	@Override
	public void show() {
		// TODO Auto-generated method stub
		Interf1.super.show();
	}
	
	

	public static void main(String[] args) {
		InterfTest t=new InterfTest();
		t.run();
		t.show();
	}

}
