package starPrint;

import java.util.Scanner;

class MyThread extends Thread{
	Test test;
	int row;
	
	MyThread(Test test,int row){
		this.test=test;
		this.row=row;
	}
	
	
	public void run() {
		try {
			this.test.printStart(this.row);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}

public class Test {
	
	public synchronized void printStart(int num) throws InterruptedException {

	
		int number=num;
		int temp=number;
		
		for(int row=1;row<=number;row++ ) {
			for(int k=1;k<temp;k++) {
				System.out.print(" ");
			}
			temp--;
			
			for(int i=1;i<=row;i++)
				System.out.print("* ");
			
			System.out.println();
			Thread.sleep(1000);
			
		}
		
		
	
	}
	
	public static void main(String[] args) throws InterruptedException {
		
		Test test=new Test();
		
		MyThread t1=new MyThread(test,4);
		MyThread t2=new MyThread(test,6);
		t1.start();
		//t1.join();
		t2.start();
		
		System.out.println("Main Done");
		
	}

}
