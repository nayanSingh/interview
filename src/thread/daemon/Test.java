package thread.daemon;

public class Test {
	
	public static void main(String[] args) {
		
		Thread t1=new Thread(new DaemonThread());
		Thread t2=new Thread(new WorkerThread());
		t1.setDaemon(true);
		t1.start();
		t2.start();
		
	}

}
