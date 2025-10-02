package testInterfacees.use;

public class Parents implements Detail{
	
	private String name;

	public Parents(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public void getAllName() {
		System.out.println(this.name);
		
	};

}
