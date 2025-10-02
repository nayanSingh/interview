package thread.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

import sun.jvm.hotspot.ui.table.SortHeaderCellRenderer;

public class TestCachedThreadPool {
    //	Creates a thread pool that creates new threads as needed,
	//but will reuse previously constructed threads when they are available.
	//These pools will typically improve the performance of programs that execute many short-lived asynchronous tasks. 
	//Calls to execute will reuse previously constructed threads if available. 
	//If no existing thread is available, a new thread will be created and added to the pool.
	//Threads that have not been used for sixty seconds are terminated and removed from the cache. 
	//Thus, a pool that remains idle for long enough will not consume any resources. 
	//Note that pools with similar properties but different details (for example, timeout parameters)
	//may be created using ThreadPoolExecutor constructors.
	
	public static void main(String[] args) {
		ExecutorService service = Executors.newCachedThreadPool();
		ThreadPoolExecutor ex=(ThreadPoolExecutor)service;
		System.out.println(ex.getPoolSize());
		service.execute(new Task("Task 1"));
		service.execute(new Task("Task 2"));
		System.out.println(ex.getPoolSize());
		try {
			Thread.sleep(62000);
			System.out.println(ex.getPoolSize());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	/// Means increase pool size based on requirement 

}
