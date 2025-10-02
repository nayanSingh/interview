package thread.volatilekey;
//https://www.udemy.com/course/multithreading-and-parallel-computing-in-java/learn/lecture/6175926#overview

class Worker implements Runnable {
	///// Save variable in main memory
	/// volatile keyword guaranty that thread CPU does not cache variable value
	private volatile boolean terminated;
	// Save variable in cache
	// private boolean terminated;
	// Note: If we will not use volatile keyword then may be possible threads(Main
	// and Worker) put value in main memory.Then they work same as volatile
	// keyword
	// Note: If we will not use volatile keyword then may be possible both thread
	// worked in same CPU core and value cased. Then they work same as volatile
	// keyword

	@Override
	public void run() {
		while (!terminated) {
			System.out.println("Worker class is running .....");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public boolean isTerminated() {
		return terminated;
	}

	public void setTerminated(boolean terminated) {
		this.terminated = terminated;
	}

}

public class Volatile {

	public static void main(String[] args) {
		Worker worker = new Worker();
		Thread t1 = new Thread(worker);
		t1.start();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		worker.setTerminated(true);
		System.out.println("Algorithm is terminated");
	}
}
