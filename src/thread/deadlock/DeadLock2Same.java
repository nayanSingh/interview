package thread.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class Worker{

	
	Lock lock1=new ReentrantLock();
	Lock lock2=new ReentrantLock();
	
	public void process1() {
		lock1.lock();
		System.out.println("Process1 Started");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		lock2.lock();
		System.out.println("Process1 aquire lock 2");
		lock1.unlock();
		lock2.unlock();
	}
	
	public String process2() {
		lock2.lock();
		System.out.println("Process2 Started");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		lock1.lock();
		System.out.println("Process2 aquire lock 1");
		lock2.unlock();
		lock1.unlock();
		return null;
	}
	


}

public class DeadLock2Same {
	
	
	
	public static void main(String[] args) {
		Worker worker=new Worker();
		new Thread(worker::process1,"process1").start();
		new Thread(worker::process2,"process2").start();
	}

}
