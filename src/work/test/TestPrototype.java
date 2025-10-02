package work.test;

public class TestPrototype {
	
	public static void main(String[] args) {
		  PrototypeFactory.initialize();
		  User user = PrototypeFactory.getInstance(1);
		  System.out.println(user.hashCode());
		  User user1 = PrototypeFactory.getInstance(1);
		  System.out.println(user1.hashCode());
	}

}
