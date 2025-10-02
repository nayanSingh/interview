package thread.executor;

public class Task extends Thread{
	
	private String name;
	
	public Task(String name) {
		this.name=name;
	}
	
	public void run() {
		try {
			System.out.println(name+" Execution Started");
			Thread.sleep(8000);
			System.out.println(name+" Execution Done");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
