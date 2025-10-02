package rough;

import java.io.FileNotFoundException;

public class Simple extends S {
	public void msg() throws Exception
	{
		System.out.println("Hello java");
	}// C.T.Error

	public static void main(String args[]) {
		Simple obj = new Simple();
		try {
			obj.msg();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

    class S{  
    public void msg() throws FileNotFoundException
    {System.out.println("Hello java");}  
    }  
      
 /* pri
  	def
  		pro
  			pub
*/