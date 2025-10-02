package thread;
//to control the Main Thread
public class Th1 {
	 
	
	  public static void main(String[] args) {
	    for(char c = 'A';c<='Z';c++)
	    {
	      System.out.print("\t"+c);
	      try{ Thread.sleep(1000); }catch(Exception ex) {}
	    } 
	  }
	}



