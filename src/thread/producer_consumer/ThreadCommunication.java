package thread.producer_consumer;

import java.util.ArrayList;
import java.util.List;
///Object based intrinsic lock and use of wait and notify method for thread communication
class Processor {

	private List<Integer> list = new ArrayList<Integer>();
	private final Integer UPPER_LIMIT = 5;
	private final Integer LOWER_LIMIT = 0;
	private final Object lock = new Object();
	private int value=0;

	public void produce() throws InterruptedException {
		synchronized (lock) {
			while (true) {
				if (list.size() == UPPER_LIMIT) {
					System.out.println("Waiting to remove element..");
					value=0;
					lock.wait();
				}else {
					System.out.println("Value going to add is "+ value);
					list.add(value);
					value++;
					lock.notify();
				    Thread.sleep(1500);
				}
			}
		}
	}

	public void consume() throws InterruptedException{
		synchronized (lock) {
			while (true) {
				if (list.size() == LOWER_LIMIT) {
					System.out.println("Waiting to add element..");
					lock.wait();
				}else {
					System.out.println("Value going to remove is "+list.remove(value));
					lock.notify();
					Thread.sleep(1500);
				}
			}
		}
	}

}

public class ThreadCommunication {

	public static void main(String[] args) {
		Processor p=new Processor();
		Thread t1=new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					p.produce();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		Thread t2=new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					p.consume();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t1.start();
		t2.start();

	}

}
