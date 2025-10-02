package polymorphism;

import java.io.IOException;

public class MethodOverrdingTestMain {
	public static void main(String[] args) {
		  D b=new D();
		  try {
		   b.method();
		  } catch (Exception e) {
		   e.printStackTrace();
		  }
		 }
		 
		}
		class C{
		 
		 public void method() throws NullPointerException
		 {
		 
		 }
		}
		class D extends C{
		 
		 public void method() throws Exception
		 {
		 
		 }
}
