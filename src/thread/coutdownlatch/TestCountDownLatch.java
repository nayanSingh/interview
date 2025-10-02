package thread.coutdownlatch;

import java.util.concurrent.CountDownLatch;

public class TestCountDownLatch {
	public static void main(String[] args) throws InterruptedException {
		CountDownLatch countDownLatch=new CountDownLatch(2);
		
		DevTeam devTeam1=new DevTeam(countDownLatch, "DevTeam 1");
		DevTeam devTeam2=new DevTeam(countDownLatch, "DevTeam 2");
		devTeam1.start();
		devTeam2.start();
		countDownLatch.await();
		QATeam qaTeam=new QATeam("QA Team");
		qaTeam.start();
		
		
	}

}
