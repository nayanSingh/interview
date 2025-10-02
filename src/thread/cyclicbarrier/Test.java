package thread.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class CabSystem {

	private CyclicBarrier cb;

	CabSystem(CyclicBarrier cb) {
		this.cb = cb;
	}

	public void waitingForNewPerson() {
		try {
			
			System.out.println(Thread.currentThread().getName() + " have come");
			Thread.sleep(5000);
			int await = cb.await();
			if (await == 0) {
				System.out.println("Cab Full and Started");
			}
		} catch (BrokenBarrierException | InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class Test {

	public static void main(String[] args) {
		CyclicBarrier cyclicBarrier = new CyclicBarrier(4);
		CabSystem wm = new CabSystem(cyclicBarrier);

		Runnable task = () -> {
			wm.waitingForNewPerson();
		};
		for (int i = 1; i < 5; i++) {
			new Thread(task, "Person-" + i).start();
		}
	}

}
