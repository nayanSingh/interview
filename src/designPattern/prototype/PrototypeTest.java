package designPattern.prototype;

public class PrototypeTest {
	
	public static void main(String[] args) throws CloneNotSupportedException {
		
		ObjectFactory.loadObjects();
		Base base = ObjectFactory.getInstance(1);
		System.out.println(base.getWidth());
		System.out.println(base.getHeight());
		System.out.println(base.hashCode());
		for(int i=0;i<5;i++) {
		Base base1 = ObjectFactory.getInstance(2);
		System.out.println(base1.hashCode());
		}
		
	}

}
