package thread.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallMultipleService {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ExecutorService service = Executors.newFixedThreadPool(3);
		Future<String> submit = service.submit(()->{
			 return service1();
		});
		Future<String> submit2 = service.submit(()->{
			 return service2();
		});
		Future<String> submit3 = service.submit(()->{
			 return service3();
		});
	System.out.println(submit.get());
	System.out.println(submit2.get());
	System.out.println(submit3.get());
	List<Callable<String>> list=new ArrayList<Callable<String>>();
	list.add(()->{
		 return service1();
	});
	list.add(()->{
		 return service2();
	});
	list.add(()->{
		 return service3();
	});
	List<Future<String>> invokeAll = service.invokeAll(list);
	invokeAll.stream().forEach(f->{
		try {
			System.out.println(f.get());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	});
	}

	private static String service3() {
		return "Service 3 data";
	}

	private static String service2() {
		return "Service 2 data";
	}

	private static String service1() {
		return "Service 1 data";
		
	}

}
