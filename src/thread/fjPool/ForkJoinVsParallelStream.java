package thread.fjPool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class Calculation extends RecursiveTask<Integer> {
	List<Integer> numbers;

	public Calculation(List<Integer> numbers) {
		this.numbers = numbers;
	}

	@Override
	protected Integer compute() {

		if (numbers.size() > 100) {
			Calculation task1 = new Calculation(numbers.subList(0, numbers.size() / 2));
			Calculation task2 = new Calculation(numbers.subList(numbers.size() / 2, numbers.size()));
			invokeAll(task1, task2);
		}
		return sum(numbers);
	}

	private Integer sum(List<Integer> numbers) {
		int sum = 0;
		for (Integer number : numbers) {
			sum += number;
		}
		return sum;
	}

}

public class ForkJoinVsParallelStream {

	public static void main(String[] args) {
		/// ForkJoin will better for Samll number and Stream Api Better for Large Number
		List<Integer> numbers = new ArrayList<Integer>();
		for (int i = 1; i <= 200; i++) {
			numbers.add(i);
		}
		long fjStartTime = System.currentTimeMillis();
		Calculation calculation = new Calculation(numbers);
		Integer result = calculation.invoke();
		long fjEndTime = System.currentTimeMillis();
		long timeTaken = (fjEndTime - fjStartTime);
		System.out.println(result + " with Fork Join taken " + timeTaken + " MiliSecond");
		long sStartTime = System.currentTimeMillis();
        Integer sum = numbers.parallelStream().reduce(0,(i1,i2)->i1+i2);
    	long sEndTime = System.currentTimeMillis();
    	long sTimeTaken=sEndTime-sStartTime;
    	System.out.println(sum + " with Stream api taken " + sTimeTaken + " MiliSecond");
    	
    	numbers.parallelStream().forEach(n->{
    		System.out.println(Thread.currentThread().getName());
    	});
    	
    	ForkJoinPool
	}

}
