package thread.fjPool;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;


class Task extends RecursiveAction{
	private int simulatedWork;
	
	
	Task(int simulationValue){
		this.simulatedWork=simulationValue;
	}

	@Override
	protected void compute() {
		
		if(this.simulatedWork>100) {
			System.out.println("Parllel execution and split the task..."+simulatedWork);
			Task action1=new Task(this.simulatedWork/2);
			Task action2=new Task(this.simulatedWork/2);
//			action1.fork();
//			action2.fork();
//			action1.join();
//			action1.join();
			invokeAll(action1,action2);
		}else {
			System.out.println("Task is too small so sequential execution is fine");
			System.out.println("Size of task is "+simulatedWork);
			System.out.println(Thread.currentThread().getName());
		}
		
	}
	
}

public class TestRecursiveAction {
	
	public static void main(String[] args) {
		//ForkJoinPool pool=new ForkJoinPool();
		Task action=new Task(800);
		action.invoke();
	}

}
