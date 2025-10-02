package thread.fjPool;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.RecursiveAction;

class SimpleForkJoin extends RecursiveAction {

	int size;
	List<Integer> numbers;

	SimpleForkJoin(List<Integer> numbers) {
		this.numbers = numbers;
	}

	@Override
	protected void compute() {
		System.out.println("List Size is "+numbers.size());
		if (numbers.size() > 900000) {
			SimpleForkJoin action1 = new SimpleForkJoin(numbers.subList(0, numbers.size() / 2));
			SimpleForkJoin action2 = new SimpleForkJoin(numbers.subList(numbers.size() / 2, numbers.size()));
			invokeAll(action1, action2);
		} else {
			for (Integer num : numbers) {
				if (num % 2 == 0)
					System.out.println(num + " is even by " + Thread.currentThread().getName());
				else
					System.out.println(num + " is odd by " + Thread.currentThread().getName());
			}
		}
	}

}

public class DivideListFJ {

	public static void main(String[] args) {
		List<Integer> numbers=new ArrayList<>();
		for(int i=1;i<=1000000;i++) {
			numbers.add(i);
		}
		//List<Integer> numbers = Arrays.asList(new Integer[] { 22, 44, 55, 10, 20, 11, 123, 34, 51, 39 });
		// ForkJoinPool pool=new ForkJoinPool();
		long startTime = System.currentTimeMillis();
		SimpleForkJoin action = new SimpleForkJoin(numbers);
		action.invoke();
		long endTime = System.currentTimeMillis();
		
	
		
		long startTime1 = System.currentTimeMillis();
		for (Integer num : numbers) {
			if (num % 2 == 0)
				System.out.println(num + " is even by " + Thread.currentThread().getName());
			else
				System.out.println(num + " is odd by " + Thread.currentThread().getName());
		}
		///
		long executionTime=endTime-startTime;
		System.out.println("Time Taken by fork Join");
		System.out.println(executionTime/1000);
		//////
		
		long endTime1 = System.currentTimeMillis();
		long executionTime1=endTime1-startTime1;
		System.out.println("Time Taken Single Thread");
		System.out.println("List Size:"+numbers.size());
		System.out.println(executionTime1/1000);


	}

}
