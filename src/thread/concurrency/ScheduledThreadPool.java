package thread.concurrency;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool {

	private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
	static ScheduledFuture<?> t;
	  private int attempt = 1;
	public void startScheduleTask() {
		t=scheduler.scheduleAtFixedRate(new Runnable() {
			public void run() {
				try {
					getDataFromDatabase();
					 if (++attempt > 5) {
						  t.cancel(false);
			            }
				} catch (Exception ex) {
					ex.printStackTrace(); // or loggger would be better
				}
			}
		}, 0, 5, TimeUnit.SECONDS);
	}

	private void getDataFromDatabase() {
		System.out.println("getting data...");
	}

	public static void main(String[] args) {
		ScheduledThreadPool ste = new ScheduledThreadPool();
		ste.startScheduleTask();
	}
}
