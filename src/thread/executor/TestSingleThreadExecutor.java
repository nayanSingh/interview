package thread.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestSingleThreadExecutor {
	
	public static void main(String[] args) {
		ExecutorService service = Executors.newSingleThreadExecutor();
		service.execute(new Task("Task 1"));
		service.execute(new Task("Task 2"));
		service.execute(new Task("Task 3"));
		service.shutdown();
		
	}

}
