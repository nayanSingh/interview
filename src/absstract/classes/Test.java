package absstract.classes;

import work.TestNull;

public class Test implements TestNull {

	@Override
	public void run() {
		System.out.println("Run Implementation");

	}

	public static void main(String[] args) {
// 
//        TestNull   t=new Test();
//        t=null;
//        t.run();
        
        SubClass subClass = new SubClass();
        subClass.run();
        subClass.start();
	}

}
