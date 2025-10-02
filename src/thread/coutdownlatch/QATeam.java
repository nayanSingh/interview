package thread.coutdownlatch;

public class QATeam extends Thread{
	
	public QATeam(String name) {
		super(name);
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
		
	}

}
