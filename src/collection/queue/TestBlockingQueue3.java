package collection.queue;

import java.util.concurrent.ArrayBlockingQueue;

class Processer {

}

public class TestBlockingQueue3 {

	public static void main(String[] args) {
		ArrayBlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<Integer>(5);
		Thread t1 = new Thread(() -> {
			while (true) {
				try {
					blockingQueue.put(blockingQueue.size());
					blockingQueue.put(blockingQueue.size());
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		Thread t2 = new Thread(() -> {
			while (true) {
				try {
					System.out.println(blockingQueue.take());
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		t1.start();
		t2.start();
	}

}
