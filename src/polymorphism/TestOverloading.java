package polymorphism;

public class TestOverloading {
	
	   public void add(long a,long b){
		  System.out.println("In First Method");
		  System.out.println(a+b);
		}

		public void add(long a,int b){
			System.out.println("In Second Method");
			System.out.println(a+b);
		}
		
		public void setObject(String s){
			System.out.println("In the String Method");
			System.out.println(s);
		}
		
		public void setObject(Object o){
			System.out.println("In the Object Method");
			System.out.println(o);
		}
		
		
		public static void main(String[] args) {
			String s;
			TestOverloading t=new TestOverloading();
			t.add(10, 10);
			t.setObject(new Object());
		}

}
