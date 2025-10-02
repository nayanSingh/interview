package collection.queue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

//Added in java 1.5
//belong to java.utils.concurrent package
//Provide wait over Queue
//Thread Safe
//Atomic methods
//LinkedBlockingQueue,ArrayBlockingQueue,PriorityBlockingQueue
//put(Object) , take() methods
public class TestBlockingQueue {
	public static void main(String[] args) {
		
		BlockingQueue<Message> blockingQueue=new ArrayBlockingQueue<Message>(5);
		Producer producer=new Producer(blockingQueue);
		
		new Thread(producer).start();
		Consumer consumer=new Consumer(blockingQueue);
		consumer.start();
		
		System.out.println("Task Done");
		
		
	}

}
