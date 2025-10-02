package thread;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

class Passenger implements Runnable {

	private CyclicBarrier bareier;

	Passenger(CyclicBarrier bareier) {
		this.bareier = bareier;
	}

	@Override
	public void run() {
		try {

			
			try {
				int await = bareier.await();
				System.out.println(Thread.currentThread().getName() + " Boarded");
				Thread.sleep(2000);
				if (await == 0)
					System.out.println("Cab Ready to move");
			} catch (BrokenBarrierException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

}

public class Test {

	public static void main(String[] args) {

		CyclicBarrier barrier = new CyclicBarrier(2);

		Thread t1 = new Thread(new Passenger(barrier), "Passenger1");
		t1.start();
		Thread t2 = new Thread(new Passenger(barrier), "Passenger2");
		t2.start();
		Thread t3 = new Thread(new Passenger(barrier), "Passenger3");
		t3.start();
		Thread t4 = new Thread(new Passenger(barrier), "Passenger4");
		t4.start();

		Thread t5 = new Thread(new Passenger(barrier), "Passenger5");
		t5.start();

	}

}
