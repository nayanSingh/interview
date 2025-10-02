package thread.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class TestFixedThreadPool {

	public static void main(String[] args) {
		System.out.println("Main Execution Started");
//		ExecutorService service = new ThreadPoolExecutor(10, 10,
//                 0L, TimeUnit.MILLISECONDS,
//                 new LinkedBlockingQueue<Runnable>());
		ExecutorService service = Executors.newFixedThreadPool(2);
		service.execute(new Task("Task1"));
		service.execute(new Task("Task2"));
		service.execute(new Task("Task3"));
		System.out.println("Main Executed");
		service.shutdown();
	}

}
