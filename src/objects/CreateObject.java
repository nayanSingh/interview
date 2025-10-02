package objects;

public class CreateObject {
	
	public static void main(String[] args) {
		
		try {
		Main m=	(Main) Class.forName("objects.Main").newInstance();
		m.test();
		Main m1=new Main();
		m1.test();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void test() {
		System.out.println("Test");
	}

}
