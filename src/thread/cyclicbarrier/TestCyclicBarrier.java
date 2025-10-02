package thread.cyclicbarrier;

import java.util.concurrent.CyclicBarrier;

public class TestCyclicBarrier {
	
	public static void main(String[] args) {
		
		CyclicBarrier cabCapacity=new CyclicBarrier(4);
		
		PassengerThread p1=new PassengerThread("P1", cabCapacity, 1000);
		PassengerThread p2=new PassengerThread("P2", cabCapacity, 2000);
		PassengerThread p3=new PassengerThread("P3", cabCapacity, 3000);
		PassengerThread p4=new PassengerThread("P4", cabCapacity, 4000);
		PassengerThread p5=new PassengerThread("P5", cabCapacity, 5000);
		PassengerThread p6=new PassengerThread("P6", cabCapacity, 6000);
		PassengerThread p7=new PassengerThread("P7", cabCapacity, 7000);
		PassengerThread p8=new PassengerThread("P8", cabCapacity, 8000);
		p1.start();
		p2.start();
		p3.start();
		p4.start();
		p5.start();
		p6.start();
		p7.start();
		p8.start();
		
		
	}

}
