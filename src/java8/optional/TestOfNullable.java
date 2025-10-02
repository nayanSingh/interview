package java8.optional;

import java.util.Optional;

public class TestOfNullable {

	public static void main(String[] args) {
		String[] str = new String[10];
		str[5]="Nayan";
		 // It returns non-empty Optional if value is present, otherwise returns an empty Optional 
		Optional<String> checkNull = Optional.ofNullable(str[5]);
		if (checkNull.isPresent()) { // check for value is present or not
			String lowercaseString = str[5].toLowerCase();
			System.out.println(lowercaseString);
		} else
			System.out.println("string value is not present");
		
		
		
		/////
		checkNull.ifPresent(data->System.out.println(data));
	}
}
