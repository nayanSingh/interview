package thread.fjPool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RecursiveAction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class SampleTest extends RecursiveAction{
	List<Integer>list;
	SampleTest(List<Integer>list ){
		this.list=list;
	}

	@Override
	protected void compute() {
		if(list.size()>4) {
			SampleTest test1=new SampleTest(list.subList(0, list.size()/2));
			SampleTest test2=new SampleTest(list.subList(list.size()/2, list.size()));
			invokeAll(test1,test2);
		}else {
			for(Integer i:list) {
				if(i%2==0) {
					System.out.println(i+" is Even by "+Thread.currentThread().getName()+" List Size with "+list.size());
				}else {
					System.out.println(i+" is Odd by "+Thread.currentThread().getName()+" List Size with "+list.size());
				}
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
}

public class TestForkRecursiveAction {
	
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		
		IntStream.range(1, 100).forEach(i->{
			list.add(i);
		});
		
		SampleTest test=new SampleTest(list);
		test.invoke();
		
	}

}
