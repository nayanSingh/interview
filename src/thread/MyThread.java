package thread;

public class MyThread extends Thread{
	
	  MyThread(String s)
	  {
	  	super(s); // thread create with s name
	  	start();
	  }
	  public void run()
	  {
	  	for(int i=1;i<=5;i++)
	  	{
	  	  System.out.println(getName()+" - Thread here.");
	  	  try {sleep(500); }catch(Exception ex) {}	
	  	}
	  }
	}




