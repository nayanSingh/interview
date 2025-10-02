package thread;

public class TransactionService implements Runnable {

	private Account account;

	public TransactionService(Account account) {

		this.account = account;

	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public void run() {
		int i = 0;
		try {
			Thread.sleep(2000);
			System.out.println(Thread.currentThread().getName()+":"+Thread.currentThread().getState());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		while (i < 5) {
			withdraw(2000);
			if(account.getBailance()<=0)
				System.out.println("Amount Overdue");
			i++;
		}
	}

	public  synchronized void withdraw(Integer withdrawAmount)  {
		Integer bailance = this.account.getBailance();
		if (bailance >=withdrawAmount) {
			System.out.println("By "+Thread.currentThread().getName() + " someone is going to withdraw $ " + withdrawAmount);
			try {
				//System.out.println(Thread.currentThread().getName()+":"+Thread.currentThread().getState());
				Thread.sleep(3000);
//				  notify();
//			      wait();
				System.out.println(Thread.activeCount());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			account.withdraw(withdrawAmount);
			System.out.println("By "+Thread.currentThread().getName() + " withdraw completed of $ " + withdrawAmount);
		} else {
			System.err.println("Not enough in account for ="+Thread.currentThread().getName()+" to withdraw , Current bailance is "+account.getBailance());
		}
	}
}
