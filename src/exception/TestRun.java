package exception;

public class TestRun {
	public static void main(String aa[])
	{
	  int a,b,c;
		 try{
			 a=Integer.parseInt(aa[0]);
			 if(a>2000)
				throw new Nayanexp(a);
			 System.out.println(a+" is valid number");
		 }
catch(Exception e){
	try {
		throw new Nayanexp(2);
	} catch (Exception e1) {
		System.out.println(e1);
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
	
	System.out.println(e);
	}
	}
}
