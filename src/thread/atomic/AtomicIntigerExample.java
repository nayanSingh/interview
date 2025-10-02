package thread.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicIntigerExample {
	// for method 1 and 2
	//private static int count = 0;
	private static AtomicInteger count = new AtomicInteger(0);

	public static void main(String[] args) {

		AtomicIntigerExample atomic = new AtomicIntigerExample();
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=1;i<=1000;i++)
				atomic.increment();
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				for(int i=1;i<=1000;i++)
					atomic.increment();
			}
		});
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Count is= "+ count);
		
	}
/// result will be wrong
//	private static void increment() {
//		count++;
//	}
	//result will be correct
//	private static synchronized void increment() {
//		count++;
//	}
	
	private static void increment() {
		count.getAndIncrement();
	}

}
