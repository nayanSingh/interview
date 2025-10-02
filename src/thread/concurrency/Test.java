package thread.concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Test {
	public static void main(String[] args) {
		ExecutorService execcutor = Executors.newFixedThreadPool(2);
		execcutor.execute(new Thread(()->System.out.println("Thread 1 Running")));
		execcutor.execute(new Thread(()->System.out.println("Thread 2 Running")));
		execcutor.execute(new Thread(()->System.out.println("Thread 3 Running")));
		execcutor.shutdown();
	}
}
