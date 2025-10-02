package designPattern.chainofResponsebility;

public class Client {
	
	public static void main(String[] args) {
		Level1RequestHandler l1=new Level1RequestHandler();
		Level2RequestHandler l2=new Level2RequestHandler();
		Level3RequestHandler l3=new Level3RequestHandler();
		
		l1.nextHandler(l2);
		l2.nextHandler(l3);
		
		
		Request r1=new Request(Preority.BASIC);
		Request r2=new Request(Preority.INTERMEDIATE);
		Request r3=new Request(Preority.CRITICAl);
		Request r4=new Request(Preority.EXCEPTIONAL);
		l1.handleRequest(r1);
		l1.handleRequest(r2);
		l1.handleRequest(r3);
		l1.handleRequest(r4);
	}

}
