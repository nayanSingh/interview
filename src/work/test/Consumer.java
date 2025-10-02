package work.test;

import java.util.Queue;

public class Consumer {

	Queue<String> queue;
	Object lock;

	public Consumer(Queue<String> queue, Object lock) {
		super();
		this.queue = queue;
		this.lock = lock;
	}

	public void consume() throws InterruptedException {
		synchronized (this.queue) {
			while (true) {
				if (queue.size() == 0) {
					System.out.println("Consumer waiting to add elemnt");
					try {
						this.queue.wait();
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				} else {
					Thread.sleep(1000);
					String poll = queue.poll();
					System.out.println("Consumer Removed element: " + poll);
					this.queue.notify();
				}

			}

		}
	}
}
