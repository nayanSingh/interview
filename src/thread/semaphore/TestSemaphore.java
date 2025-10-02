package thread.semaphore;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.stream.IntStream;

public class TestSemaphore {

	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(3);
		ExecutorService service = Executors.newFixedThreadPool(50);
		IntStream.rangeClosed(1, 10).forEach(i -> service.execute(new Task(semaphore)));
		service.shutdown();

	}

}

class Task extends Thread {
	private Semaphore semaphore;

	 public Task(Semaphore semaphore) {
		this.semaphore = semaphore;
	}

	@Override
	public void run() {
		try {
			semaphore.acquire();
			System.out.println(Thread.currentThread().getName()+" Aquire the Limit");
			getData();
			System.out.println(Thread.currentThread().getName()+" Done Task release the Limit");
			semaphore.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void getData() throws InterruptedException {
		System.out.println("Getting Data...");
		Thread.sleep(10000);
	}

}

