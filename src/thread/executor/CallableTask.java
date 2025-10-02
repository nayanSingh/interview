package thread.executor;

import java.util.concurrent.Callable;

public class CallableTask  implements Callable<String>{
	
	private String name;

	public CallableTask(String name) {
		this.name=name;
	}

	@Override
	public String call() throws Exception {

		try {
			System.out.println(name+" Execution Started");
			Thread.sleep(8000);
			System.out.println(name+" Execution Done");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return "Success "+ name;
	}

}
