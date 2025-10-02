package thread.coutdownlatch;

import java.util.concurrent.CountDownLatch;

public class DevTeam extends Thread {
	
	
	private CountDownLatch countDownLatch;

	public DevTeam(CountDownLatch countDownLatch,String name) {
		super(name);
		this.countDownLatch=countDownLatch;
	}
	
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName()+" Started Work");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(Thread.currentThread().getName()+" Finished Work");
		countDownLatch.countDown();
		
	}

}
