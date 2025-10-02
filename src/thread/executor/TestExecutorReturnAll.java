package thread.executor;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class TestExecutorReturnAll {

	private static ExecutorService service;

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		service = Executors.newFixedThreadPool(2);
		List<CallableTask> tasks = List.of(new CallableTask("Task 1"), new CallableTask("Task 2"),
				new CallableTask("Task 3"));
		List<Future<String>> results = service.invokeAll(tasks);
		for (Future<String> result : results) {
			System.out.println(result.get());
		}
		
		service.shutdown();
	}

}
