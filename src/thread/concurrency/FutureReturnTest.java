package thread.concurrency;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureReturnTest {
	
	public static void main(String[] args) {
		ExecutorService service=Executors.newSingleThreadExecutor();
		
		
		Future<String>result= service.submit(()->{
			return "abc";
		});
		try {
			System.out.println(result.get());
		} catch (InterruptedException | ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//
		
		Callable<String> task1=()->Thread.currentThread().getName();
		try {
			List<Future<String>> result2= service.invokeAll(Arrays.asList(task1,task1));
			if(result!=null) {
			result2.stream().forEach((rs)->{
				try {
					System.out.println(rs.get());
				} catch (InterruptedException | ExecutionException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
