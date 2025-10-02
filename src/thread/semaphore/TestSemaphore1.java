package thread.semaphore;

import java.util.concurrent.Semaphore;

class WashingMachine {

	private Semaphore semaphore;

	WashingMachine(Semaphore semaphore) {
		this.semaphore = semaphore;
	}

	public void wash() {
		try {
			semaphore.acquire();
			Thread.sleep(5000);
			System.out.println(Thread.currentThread().getName() + " Wahing");
			semaphore.release();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class TestSemaphore1 {

	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(3);
		WashingMachine wm = new WashingMachine(semaphore);
		
		Runnable task = () -> {
			wm.wash();
		};
		for (int i = 0; i < 5; i++) {
			new Thread(task).start();
		}
	}

}
