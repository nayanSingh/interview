package designPattern.creational.builder;

public class User1 {
	
	private final String name;
	private final int age;
	
	private User1(User1Builder builder){
		this.name=builder.name;
		this.age=builder.age;
	}
	
	
	
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}



	static class  User1Builder{
		
		private String name;
		private int age;
		
		User1Builder(){
			
		}
		
		public static User1Builder builder() {
			return new User1Builder();
		}
		
		public User1Builder setUserName(String name) {
			this.name=name;
			return this;
		}
		public User1Builder setUserAge(int age) {
			this.age=age;
			return this;
		}
		
		public User1 build() {
			return new User1(this);
		}
		
	}
	
	public static void main(String[] args) {
		User1 user = User1Builder.builder().setUserName("Nayan").setUserAge(30).build();
		System.out.println(user.getName()+"---"+user.getAge());
	}

}
