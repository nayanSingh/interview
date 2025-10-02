package allKeyWords;

import java.util.logging.Level;

public class ChangeMaker extends Thread {
	@Override
	public void run() {

		int local_value = MY_INT;
		while (MY_INT < 5) {

			System.out.println("Incrementing MY_INT to {0}" + local_value + 1);
			MY_INT = ++local_value;
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
