package thread;

public class CheckAccountBailance {
	public static void main(String[] args) {

		Account account = new Account("Nayan", 12000);

		TransactionService transactionService = new TransactionService(account);

		Thread t1 = new Thread(transactionService);
		Thread t2 = new Thread(transactionService);
		t1.setName("Net Banking");
		t2.setName("ATM");
		t1.start();
		t2.start();
		System.out.println(account);
	}
}
