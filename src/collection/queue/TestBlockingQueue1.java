package collection.queue;

import java.util.concurrent.ArrayBlockingQueue;

class Producer1 extends Thread {

	private ArrayBlockingQueue<Object> blockingQueue;

	Producer1(ArrayBlockingQueue<Object> blockingQueue) {
		this.blockingQueue = blockingQueue;

	}

	@Override
	public void run() {
		produce();

	}

	private  void produce() {
		synchronized (blockingQueue) {
			try {
				while (true) {
					if (blockingQueue.size() == 5) {
						System.out.println("Producer waiting for remove");
						blockingQueue.wait();
					} else {
						String str = "" + blockingQueue.size() + 1;
						System.out.println("Producer produce value: " + str);
						blockingQueue.put(str);
						blockingQueue.notify();
						Thread.sleep(1000);
					}
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

class Consumer1 extends Thread {

	private ArrayBlockingQueue<Object> blockingQueue;

	Consumer1(ArrayBlockingQueue<Object> blockingQueue) {
		this.blockingQueue = blockingQueue;

	}

	@Override
	public void run() {
		consume();

	}

	private void consume() {
		synchronized (blockingQueue) {
			try {
				while (true) {
					if (blockingQueue.size() == 0) {
						System.out.println("Consumer waiting to add element");
						blockingQueue.wait();
					} else {
						System.out.println("Consumer consume value: " + blockingQueue.take());
						blockingQueue.notify();
					}

				}

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

public class TestBlockingQueue1 {

	public static void main(String[] args) throws InterruptedException {
		ArrayBlockingQueue<Object> blockingQueue = new ArrayBlockingQueue<>(10);

//		blockingQueue.add("Pawan");
//		blockingQueue.put("Ratan");
//		blockingQueue.put("Gaurav");
//		blockingQueue.put("Nayan");
//		blockingQueue.put("Saurabh");

		System.out.println(blockingQueue);
		System.out.println(blockingQueue.peek());
		System.out.println(blockingQueue);

		Producer1 t1 = new Producer1(blockingQueue);
		t1.start();
		Consumer1 t2 = new Consumer1(blockingQueue);
		t2.start();

	}

}
