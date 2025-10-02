package java8;

import java.util.Optional;

public class OptionalTest {
	public static void main(String[] args) {
		try {
		// Case 1 if value present
		Optional<Object> opt = Optional.ofNullable("Hello");
		System.out.println(opt.orElseThrow(()->new IllegalAccessException("My Exception")));
		// Case 2 if value not present
		opt = Optional.ofNullable(null);
		System.out.println(opt.orElseThrow(()->new IllegalAccessException("My Exception")));
		}catch (Exception e) {
			System.out.println(e);
		}
		
	}
}
