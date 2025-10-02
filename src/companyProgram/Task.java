package companyProgram;

import java.util.concurrent.ExecutorService;

class Task implements Runnable {

	static volatile int count = 1;

	Task() {
		//this.start();
	}

	public void run() {

		System.out.println(Thread.currentThread().getName()+": "+count++);
	}

	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) {
			ExecutorService service=ThreadPool.getThreadPool();
			service.execute(new Task());
			service.shutdown();
		}

	}
}
