package work.test;

import java.util.ArrayDeque;
import java.util.Queue;

public class TestQueue {

	public static void main(String[] args) {
		Queue<String> queue = new ArrayDeque<String>();
		Object lock = new Object();
		Producer p = new Producer(queue, lock);

		Consumer c = new Consumer(queue, lock);

		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					p.produce();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		});
		t1.start();
		Thread t2=new Thread(()->{
			try {
				c.consume();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		t2.start();
	}

}
