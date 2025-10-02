package java8.optional;

import java.util.*;

public class TestOf {

	public static void main(String[] args) {
		
	    String[] str = new String[10];        
        str[5] = "JAVA OPTIONAL CLASS EXAMPLE"; 
	 // It returns a non-empty Optional
		Optional<String> optional = Optional.of(str[5]);
		System.out.println(optional.filter(s->s.equals("Abc")));
		System.out.println(optional.filter(s->s.equals("JAVA OPTIONAL CLASS EXAMPLE")));
		
		System.out.println("Getting value: "+optional.get()); 

	}

}
