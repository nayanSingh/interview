package thread.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
//In case of MySQL, you can use, SELECT FOR UPDATE statement for locking the records. Lock will not be released until the transaction completes or rolls back. More on the same here.
public class FixedThreadPool {
	
	public static void main(String[] args) {
		ExecutorService service=Executors.newFixedThreadPool(10);
		
		for(int i=0;i<10;i++)
		service.execute(new Task());
		
		service.shutdown();
	}
	
	static class Task implements Runnable{
		@Override
		public void run() {
			System.out.println(Thread.currentThread().getName());
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
		
	}

}
