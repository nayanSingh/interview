package collection.queue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {

	private BlockingQueue<Message> queue;

	public Producer(BlockingQueue<Message> queue) {
		this.queue = queue;
	}

	@Override
	public void run() {
		try {
			for (int i = 0; i <= 100; i++) {
				Thread.sleep(500);
				Message message = new Message(" " + i);
				queue.put(message);
				System.out.println("Produce " + message.getMsg());
			}
			Message message = new Message("exit");
			queue.put(message);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
