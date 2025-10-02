package work.test;

import java.util.concurrent.Semaphore;

public class Nitish {
	
	public static void main(String[] args) {
		Semaphore semaphore=new Semaphore(1);
		String str="hhhoooohhhohohoo";
		
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					semaphore.acquire();
					System.out.println(Thread.currentThread().getName());
					String subString;
					for(int i=0;i<str.length();i++) {
						""
						
					}
					semaphore.release();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					semaphore.acquire();
					System.out.println(Thread.currentThread().getName());
					semaphore.release();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
			}
		});
		t1.start();
		t2.start();
	}

}
