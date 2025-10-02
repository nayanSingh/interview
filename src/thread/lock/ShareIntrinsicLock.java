package thread.lock;

class Process {

	public void produce() throws InterruptedException {
		synchronized (this) {
			System.out.println("Running the produce Method");
			wait();
			System.out.println("Again in produce method");
		}
	}

	public void consume() throws InterruptedException {
		Thread.sleep(1000);
		synchronized (this) {
			System.out.println("Consume method execute");
			notify();
			System.out.println("Execute this line after notify call before release lock");
		}
	}
}
public class ShareIntrinsicLock {
	
	public static void main(String[] args) {


		Process p = new Process();
		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					p.produce();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		Thread t2 = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					p.consume();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		t1.start();
		t2.start();

	
	}

}
