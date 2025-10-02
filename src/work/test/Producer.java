package work.test;

import java.util.Queue;

public class Producer {

	Queue<String> queue;
	Object lock;

	Producer(Queue<String> queue, Object lock) {
		this.queue = queue;
		this.lock = lock;
	}

	public void produce() throws InterruptedException {
		synchronized (this.queue) {
		
			while (true) {

				if (queue.size() == 5) {
					try {
						System.out.println("Producer waiting to remove element");
						queue.wait();
							
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				} else {
					Thread.sleep(1000);
					double value= Math.random();
					queue.add("" +value);
					System.out.println("Producer Added elemet :"+value);
					queue.notify();
					
				}
			}
			
		}

	}

}
