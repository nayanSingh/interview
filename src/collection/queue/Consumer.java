package collection.queue;

import java.util.concurrent.BlockingQueue;

public class Consumer extends Thread{
	
	private BlockingQueue<Message> queue;
	
	public Consumer(BlockingQueue<Message>queue) {
		this.queue=queue;
	}
	
	public void run() {
		try {
			Message msg;
			while((msg=queue.take()).getMsg()!="exit") {
			Thread.sleep(1000);
			System.out.println("Consume "+msg.getMsg());
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
