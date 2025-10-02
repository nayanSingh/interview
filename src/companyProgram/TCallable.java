package companyProgram;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class TCallable implements Callable<Integer>{
	
	int number;
	
	TCallable(int number){
		this.number=number;
	}

	@Override
	public Integer call() throws Exception {
		int fact=1;
		for(int i=1;i<=number;i++) {
			fact=fact*i;
		}
		return fact;
	}
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService service=ThreadPool.getThreadPool();
		for (int i = 0; i < 10; i++) {
			Future<Integer> future= service.submit(new TCallable(i));
			System.out.println(future.get().intValue());
		}
		service.shutdown();

	}

}
