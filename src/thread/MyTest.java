package thread;
// Can We override Thread start method
class TestThr extends Thread{

	public void run() {
		for(int i=1;i<=5;i++)
	  	{
	  	  System.out.println(" - Thread here.");
	  	  try {Thread.sleep(1000);}catch(Exception ex) {}	
	  	}
	}
	@Override
	public synchronized void start(){
		System.out.println("Started Ha Ha Ha .....");
	}
	
}
public class MyTest {
	public static void main(String[] args) {
		TestThr th = new TestThr();
		th.start();
	}
}
