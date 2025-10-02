package thread.cyclicbarrier;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class PassengerThread extends Thread {
	
	
	private CyclicBarrier cyclicBarrier;
	private int waitingTime;

	public PassengerThread(String name,CyclicBarrier cyclicBarrier,int waitingTime) {
		super(name);
		this.cyclicBarrier=cyclicBarrier;
		this.waitingTime=waitingTime;
	}
	
	@Override
	public void run() {
				try {
			Thread.sleep(waitingTime);
			System.out.println(Thread.currentThread().getName()+" Started Work");

			int await = cyclicBarrier.await();
			if(await==0)
				System.out.println("Cab Full Ready to Go");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (BrokenBarrierException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(Thread.currentThread().getName()+" Finished Work");
		
	}

}
