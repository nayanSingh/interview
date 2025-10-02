package immutable;

public class ChildEmp extends Employee {
	
	private String myName;

	public ChildEmp(String name) {
		super(name);
		this.myName=name;
		
	}

	@Override
	public String getName() {
		return myName;
	}

	public void setMyName(String myName) {
		this.myName = myName;
	}	
	
	
}
