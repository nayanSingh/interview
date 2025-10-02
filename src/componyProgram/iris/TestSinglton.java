package componyProgram.iris;

public class TestSinglton  extends Thread {

	public void run() {
		Singleton s= Singleton.getInstatnce();
		System.out.println(s.getUrl());
	}
	
	
	public static void main(String[] args) {
		TestSinglton t1=new TestSinglton();
		TestSinglton t2=new TestSinglton();
		TestSinglton t3=new TestSinglton();
		t1.start();
		t2.start();
		t3.start();
		
			Singleton s= Singleton.getInstatnce();
			System.out.println(s);
			Singleton s1= Singleton.getInstatnce();
			System.out.println(s1);
		
	}
}
