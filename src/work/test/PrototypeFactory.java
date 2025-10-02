package work.test;

import java.util.HashMap;
import java.util.Map;

public class PrototypeFactory {

	private static Map<Integer, User> map = new HashMap<>();

	public static User getInstance(int i) {
		User user=map.get(i);
       try {
		return  (User) user.clone();
	} catch (CloneNotSupportedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       return null;
	}

	public static void initialize() {
         map.put(1, new User(1, "User1"));
         map.put(2, new User(2, "User1"));
         map.put(2, new User(3, "User1"));
	}

}
