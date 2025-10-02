package thread.fjPool;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

class SimpleRecursiveTask extends RecursiveTask<Integer> {

	private int num;

	public SimpleRecursiveTask(int num) {
		this.num = num;
	}

	@Override
	protected Integer compute() {
		// parallelization : we split the problem into 2 sub-problems
		if (num > 100) {
			System.out.println("Parallel Execution so split the task..." + num);
			SimpleRecursiveTask task1 = new SimpleRecursiveTask(num / 2);
			SimpleRecursiveTask task2 = new SimpleRecursiveTask(num / 2);
			// we add the tasks to the thread pool( parallel)
			task1.fork();
			task2.fork();
//			// wait for these tasks to be finished
			int subsolution = 0;
			subsolution += task1.join();
			subsolution += task2.join();
			return subsolution;
		} else {
			// The Problem is too small- we can use sequential approach
			System.out.println("Task is too small... we can execute it sequntially:"+num);
			return 2 * num;
		}
	}
	
	

}

public class TestRecursiveTask{
	public static void main(String[] args) {
		
		ForkJoinPool pool=new ForkJoinPool();
		SimpleRecursiveTask task=new SimpleRecursiveTask(200);
		System.out.println(pool.invoke(task));
		
	}
}
