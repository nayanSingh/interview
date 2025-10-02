package work.test;

import work.test.Request.RequestType;

public class RequestHandlerLevel3 implements RequestHandler {
	
	private RequestHandler handler;
	


	@Override
	public void handleRequest(Request request) {
      if(RequestType.LEVEL3.equals(request.getType())) {
    	  System.out.println("Request Handle by Level 3 Handler");
      }else {
    	 System.out.println("Request is critical can't handle");
      }
      
	}

	@Override
	public void nextHandler(RequestHandler handler) {
		this.handler=handler;
		
	}

}
