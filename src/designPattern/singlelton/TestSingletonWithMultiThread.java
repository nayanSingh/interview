package designPattern.singlelton;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class TestSingletonWithMultiThread {
	
	public static void main(String[] args) {
//		Singlton singlton= Singlton.getInstance();
//		System.out.println(singlton);
//		System.out.println( Singlton.getInstance());
//		System.out.println( Singlton.getInstance());
//		System.out.println( Singlton.getInstance());
//		
		Thread t1=new Thread(()->{
			System.out.println( Singlton.getInstance());
		});
		Thread t2=new Thread(()->{
			System.out.println( Singlton.getInstance());
		});
		Thread t3=new Thread(()->{
			System.out.println( Singlton.getInstance());
		});
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		t1.start();
		t2.start();
		t3.start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
		}).start();
		new Thread(()->{
			System.out.println( Singlton.getInstance());
			
		}).start();
		
	
		
		
	}

}
