package thread;

public class Account {
	
	private String accountHolder;
	private Integer bailance;
	
	public Account(String name,Integer bailance) {
		this.accountHolder=name;
		this.bailance=bailance;
	}
	
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public Integer getBailance() {
		return bailance;
	}
	public void setBailance(Integer bailance) {
		this.bailance = bailance;
	}
	
	public void withdraw(Integer withdrawAmount) {
		this.bailance=this.bailance-withdrawAmount;
	}

	@Override
	public String toString() {
		return "Account [accountHolder=" + accountHolder + ", bailance=" + bailance + "]";
	}
	
	

}
