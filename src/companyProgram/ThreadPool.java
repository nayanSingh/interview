package companyProgram;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class ThreadPool {
	public static ExecutorService getThreadPool() {

		ExecutorService service = Executors.newFixedThreadPool(10);
		return service;

		
	}
}
