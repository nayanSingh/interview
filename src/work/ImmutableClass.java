package work;


public final class ImmutableClass{
	
	 final int age;
	final  String  name; 
	
	public ImmutableClass(String name,int age){
		this.name=name;
		this.age=age;
		
		
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}
	
	
	
}