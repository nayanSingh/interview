package designPattern.creational.builder;

public class BuilderTest {

	public static void main(String[] args) {

		User user = new User.UserBuilder().
				setUserId("123")
				.setUserName("Nayan")
				.setEmail("nayan@gmail.com")
				.build();
		System.out.println(user);
		
		User user2 = User.UserBuilder.builder()
		.setUserId("345")
		.setUserName("Rakesh")
		.setEmail("rakesh@gmail.com")
		.build();
		System.out.println(user2);
	}

}
