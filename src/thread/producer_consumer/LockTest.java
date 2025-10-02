package thread.producer_consumer;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class LockWorker {

	private Lock lock = new ReentrantLock();
	private Condition condition = lock.newCondition();

	public void producer() {
		lock.lock();
		System.out.println("Produce Method...");
		try {
			condition.await();
			System.out.println("Produce Method Done.");
			Thread.sleep(2000);
			lock.unlock();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void consumer() {
		try {
			Thread.sleep(2000);
			lock.lock();
			System.out.println("Consume Method...");
			condition.signal();
			System.out.println("Consume method done.");
			lock.unlock();

		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
}

public class LockTest {

	public static void main(String[] args) {
		LockWorker worker=new LockWorker();
		Thread t1=new Thread(new Runnable() {
			@Override
			public void run() {
				worker.producer();
			}
		});
		Thread t2=new Thread(new Runnable() {
			@Override
			public void run() {
				worker.consumer();
			}
		});
		t1.start();
		t2.start();
		
	
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Program Executed");

	}

}
