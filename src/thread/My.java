package thread;

public class My {
	public static void main(String[] args) {
	    MyThread t1 = new MyThread("A");
	    MyThread t2 = new MyThread("B");
	    MyThread t3 = new MyThread("C");
	    MyThread t4 = new MyThread("D");
	    System.out.println("Main Thread exit ..............");
	  }

}
