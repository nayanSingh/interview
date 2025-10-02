package work;

public class TestMath {
	
	public static void main(String[] args) {
		int d=1660000;
	    int t=250;
		double speed=1.4444;
		//System.out.println(Math.);
		
		double a = 123.13698;

	  //  double roundOff = Math.round(a*100)/100;
		System.out.println(a * 100.0);
	    double roundOff = Math.round(a * 1000.0) / 1000.0;

	    System.out.println(roundOff);
	    
	    ////////
	    System.out.println(Math.max(45, 15));
	    
	    ///
	    System.out.println(Math.sqrt(2));
	    
	    ///
	    System.out.println((int)Math.pow(2, 3));
	    
	    Integer k=127;
	    Integer l=127;
	    System.out.println(k==l);
	    System.out.println(System.identityHashCode(k));
	    System.out.println(System.identityHashCode(l));
	    
	    k=128;
	    l=128;
	    System.out.println(k==l);
	    System.out.println(System.identityHashCode(k));
	    System.out.println(System.identityHashCode(l));
	    
		
	}

}
