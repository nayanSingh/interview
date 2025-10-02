package thread.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class TestAtomicVariable {
	  //private static int count = 0;

	/// Incorrect Result with case 1 because both thread get value from main memory
	/// but value will be inconsistency
	// private static volatile int count = 0;

	private static AtomicInteger count=new AtomicInteger();

	public static void main(String[] args) {

		Thread t1 = new Thread(TestAtomicVariable::increment1);
		Thread t2 = new Thread(TestAtomicVariable::increment2);
		Thread t3 = new Thread(TestAtomicVariable::increment2);
		Thread t4 = new Thread(TestAtomicVariable::increment2);

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Counter Value in Main Thread is " + count);

	}
///Case 1	
	/// Incorrect Result with not volatile variable because here no synchronization
	/// . So At a time both execute
	/// increment methods
//	public static void increment1() {
//	for (int i = 0; i < 1000; i++) {
//		count++;
//	}
//}
//
//public static  void increment2() {
//	for (int i = 0; i < 1000; i++) {
//		count++;
//	}
//}

	/// Case 2
	// Incorrect Result if non volatile variable Because at a time only one thread
	/// will run and use intrinsic
	/// Lock but may be variable value cased in different CPU core Cash Memory for
	/// multiple threads. So to solved this issue we need to use volatile variable
	/// with below synchronized Methods
//	public static synchronized void increment1() {
//		for (int i = 0; i < 1000; i++) {
//			count++;
//		}
//	}
//
//	/// Case 3
//	public static synchronized void increment2() {
//		for (int i = 0; i < 1000; i++) {
//			count++;
//		}
//	}

	/// Correct Result with Atomic variable
	public static void increment1() {
		for (int i = 0; i < 1000; i++) {
			//count++;
			count.getAndIncrement();
		}
	}

	public static void increment2() {
		for (int i = 0; i < 1000; i++) {
			//count++;
			count.getAndIncrement();
		}
	}

}
