package thread;

import java.util.concurrent.CountDownLatch;

public class CountDounLatchTest {
	
	public static void main(String[] args) throws InterruptedException {
		CountDownLatch countDownLatch=new CountDownLatch(3);
		
		DevTeam t1=new DevTeam(countDownLatch, "Dev-A");
		DevTeam t2=new DevTeam(countDownLatch, "Dev-B");
		DevTeam t4=new DevTeam(countDownLatch, "Dev-C");
		t1.start();
		t2.start();
		t4.start();
		countDownLatch.await();
		///
		QATeam t3=new QATeam("QA Team");
		t3.start();
		
	}

}
