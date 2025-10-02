package objectClass;

public class TestFinalizeMethod {
	
	public static void main(String[] args) {
		
		Test test = new Test();
		System.out.println(test);
		test=null;
		System.gc();
		System.out.println(test);
		
	}
	
}

class Test{
	
	int i=10;
	
	@Override
    protected void finalize() {
		System.out.println("Called Finalize Method befor garbage collection");
	}
	
	@Override
	public String toString() {
		return i+"";
	}
}
