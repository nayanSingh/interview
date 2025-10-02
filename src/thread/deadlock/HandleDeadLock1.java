package thread.deadlock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class HandleDeadLock1 {
	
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
	
	public void process2() {
		lock1.lock();
		System.out.println("Process2 Started");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		lock2.lock();
		System.out.println("Process2 aquire lock 1");
		lock2.unlock();
		lock1.unlock();
	}
	
	public static void main(String[] args) {
		HandleDeadLock1 worker=new HandleDeadLock1();
		new Thread(worker::process1,"process1").start();
		new Thread(worker::process2,"process2").start();
	}

}
