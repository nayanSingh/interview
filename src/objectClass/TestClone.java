package objectClass;


public class TestClone implements Cloneable{
	
	private final String field1="Abc";
	private int field2;
	
	public String getField1() {
		return field1;
	}
//	public void setField1(String field1) {
//		this.field1 = field1;
//	}
	public int getField2() {
		return field2;
	}
	public void setField2(int field2) {
		this.field2 = field2;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		 throw new CloneNotSupportedException(); 
	}
	
	protected String testClone() {
		return "String";
	}
	
	@Override
	public String toString() {
		return "TestClone [field1=" + field1 + ", field2=" + field2 + "]";
	}
	
	public static void main(String[] args) {
		TestClone c=new TestClone();
		//c.setField1("Test");
		c.setField2(10);
		System.out.println(c);
		
		TestClone c2 = null;
		try {
			c2 = (TestClone)c.clone();
		} catch (CloneNotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(c2);
	}
	
	

}
