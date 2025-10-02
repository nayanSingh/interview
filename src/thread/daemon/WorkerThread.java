package thread.daemon;

public class WorkerThread implements Runnable {
	
	@Override
	public void run() {
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Normal Thread have finished Task");
	}

}
