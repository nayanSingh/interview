package generics;

public class GerericTest {
	
	public static void main(String[] args) {
		Box<Integer> box=new Box<Integer>(22);
		System.out.println(box.getValue());
		System.out.println(box.getValue().getClass().getName());
		
		Box box2=new Box("Hello India");
		System.out.println(box2.getValue());
		System.out.println(box2.getValue().getClass().getName());
		
		Box<String> box3=new Box<String>();
		box3.container="OK";
		System.out.println(box3.getValue());
	}

}
