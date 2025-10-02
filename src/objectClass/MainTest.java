package objectClass;

public class MainTest{
	private int a = 10;

	public static void main(String[] args) throws InstantiationException, IllegalAccessException, ClassNotFoundException, CloneNotSupportedException{
		
		Object o=Class.forName(args[0]).newInstance();
		System.out.println(o);
		TestClone tc=new TestClone();
		System.out.println(tc.testClone());
		System.out.println(tc.clone());
		
		

	}

	public int getA() {
		return this.a;
	}

}
