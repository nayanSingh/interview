package thread;

//Example illustrates multiple threads are executing
//on the same Object at same time without synchronization.

class Line
{
	// if multiple threads(trains) will try to
	// access this unsynchronized method,
	// they all will get it. So there is chance
	// that Object's state will be corrupted.
	 synchronized public void  getLine()
	{
		for (int i = 1; i <= 10; i++)
		{
			System.out.println(Thread.currentThread().getName()+":"+i);
			try
			{
				//Thread.sleep(400);/// temporarily cease execution for specified millisecond and  method does not releases lock during Synchronization
				  // wait(1);// method releases lock during Synchronization
				 // notify();
			     // wait();
			
			}
			catch (Exception e)
			{
				System.out.println(e);
			}
		}
	}
}

class Train extends Thread
{
	// reference to Line's Object.
	Line line;

	Train(Line line,String name)
	{
		super(name);
		this.line = line;
	}

	@Override
	public void run()
	{
		line.getLine();
	}
}

class GFG
{
	public static void main(String[] args)
	{
		// Object of Line class that is shared
		// among the threads.
		Line obj = new Line();

		// creating the threads that are
		// sharing the same Object.
		Train train1 = new Train(obj,"Train1");
	
		Train train2 = new Train(obj,"Train2");
        train2.setPriority(Thread.MAX_PRIORITY);
		// threads start their execution.
		train1.start();
		try {
			train1.join(1);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		train2.start();
		
	}
}

