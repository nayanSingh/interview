package thread.deadlock;


 class A {

	synchronized public void  d1(B b) {
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Method d1");
		//b.last();
	}

	synchronized public void last() {
		System.out.println("A list");
	}
}


 class B{
	
	synchronized public void d2(A a){
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Method d2");
		a.last();
	}
	
	synchronized public void last(){
		System.out.println("B list");
	}
}

 class T1  extends Thread{
	
	public void run(){
		A a=DeadLock.a;
		B b=DeadLock.b;
		a.d1(b);  //Lock on object of A and Lock on B
	}

}

 class T2 extends Thread{
	 
	public void run(){
		A a=DeadLock.a;
		B b=DeadLock.b;
		b.d2(a);   //Lock on object of B and Lock on A
	}
}


public class DeadLock {
	
	public static A a=new A();
	public static B b=new B();
	public static void main(String[] args) throws InterruptedException {
		T1 t1=new T1();
		T2 t2=new T2();
		t1.start();
		//t1.join();
		t2.start();
		
	}
}
