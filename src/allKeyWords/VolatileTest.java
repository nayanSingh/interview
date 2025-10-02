package allKeyWords;

public class VolatileTest {
	 

	    private static volatile int MY_INT = 5;

	    public static void main(String[] args) {
	    
System.out.println(MY_INT);
	    	new ChangeListener().start();
	        new ChangeMaker().start();
}
}
