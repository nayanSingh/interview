package work.test;

import work.test.Request.RequestType;

public class ChainOfResponsibilityTest {
	
	public static void main(String[] args) {
		
		RequestHandlerLevel1 rh1=new  RequestHandlerLevel1();
		RequestHandlerLevel2 rh2=new  RequestHandlerLevel2();
		RequestHandlerLevel3 rh3=new  RequestHandlerLevel3();
		rh1.nextHandler(rh2);
		rh2.nextHandler(rh3);
		
		
		Request request=new Request();
		request.setType(RequestType.LEVEL4);
		rh1.handleRequest(request);
		
	}

}
