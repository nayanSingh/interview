package java8;

import java.util.function.Function;

public class TestFunction {
	
	public interface Square{
		
		int show(int i);
		
	}
	
	public static void main(String[] args) {
		
		Square s=(i)->i*i;
		System.out.println(s.show(4));
		
		
		
		//Predefine Function
		Function<String, String> f=(i)->{
			if(i.startsWith("N")) {
				return "OK";
			}else {
				return "NO";
			}
					
		};
		
		System.out.println(f.apply("Nayan"));
		System.out.println(f.apply("Dinesh"));
		
	}

}
