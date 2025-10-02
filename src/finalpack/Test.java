package finalpack;

public final class Test {
	
	private final String name;
	
	public Test(String name) {
		// TODO Auto-generated constructor stub
		this.name=name;
	}
	
	public String getName(){
		return this.name;
	}
	
//	public void setName(String name){
//		this.name=name;
//	}
	
	public static void main(String[] args) {
		Test t=new Test("Nayan");
		System.out.println(t.getName());
	}

}
