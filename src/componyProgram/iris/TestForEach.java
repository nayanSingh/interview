package componyProgram.iris;

import java.util.ArrayList;
import java.util.List;

public class TestForEach extends Thread {
	List<String> list;

	TestForEach(List<String> list) {
		this.list = list;
	}

	public void run() {
		
//	list.forEach(i->{
//		list.add("TEst");
//		System.out.println(list);
//	});
	list.stream().forEach(i->{
		list.add("TEst");
		System.out.println(list);
	});
	

	}

	public static void main(String[] args) {
		List<String> list = new ArrayList();
		list.add("Nayan");
		list.add("Anand");
		list.add("Ravi");

		TestForEach t1 = new TestForEach(list);
		TestForEach t2 = new TestForEach(list);
		t1.start();
		t2.start();
		//System.out.println(list);
	}

}
