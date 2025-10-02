package thread.lock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Counter {
	private int count;

	Lock lock = new ReentrantLock(true);

	//Lock lock = new ReentrantLock(true);// fairness true means first come first get lock by threads

	public void increment() throws InterruptedException {
				try {
					lock.lock();
					System.out.println(Thread.currentThread().getName());
					Thread.sleep(5);
					count++;
				} finally {
				lock.unlock();
			}
			
	
		

	}

	public int getCount() {
		return count;
	}
}

public class TestReentrantLock {

	public static void main(String[] args) throws InterruptedException {

		Counter counter = new Counter();

		Runnable task = new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 1000; i++) {
					try {
						counter.increment();
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		};

		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println(counter.getCount());

	}

}
