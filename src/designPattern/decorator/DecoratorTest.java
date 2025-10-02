package designPattern.decorator;

public class DecoratorTest {
	

	public static void main(String[] args) {
		
		Maruti maruti=new Maruti();
		
		Vehicle swift = new SwiftTop(new Swift(maruti));
		
		System.out.println(swift.cost());
		
	}

}
