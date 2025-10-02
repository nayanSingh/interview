package companyProgram;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class TestMain extends Thread {
	
	public int call() {
		System.out.println("call Called");
		return 0;
	}
	@Override
	public void run() {
		System.out.println("Running");
	}
public static void main(String arg[]){
	
	TestMain t=new TestMain();
	t.start();

}
}
