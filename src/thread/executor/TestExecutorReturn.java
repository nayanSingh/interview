package thread.executor;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutorReturn {
	
	private static ExecutorService service;

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		 service = Executors.newFixedThreadPool(2);
		 Future<String> submit1 = service.submit(new CallableTask("Task 1"));
		 Future<String> submit2 = service.submit(new CallableTask("Task 2"));
		 Future<String> submit3 = service.submit(new CallableTask("Task 3"));
		 System.out.println(submit1.get());
		 System.out.println(submit2.get());
		 System.out.println(submit3.get());
		 System.out.println("Main Executed");
		 service.shutdown();
	}
	

}
