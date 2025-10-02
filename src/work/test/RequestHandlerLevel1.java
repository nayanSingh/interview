package work.test;

import work.test.Request.RequestType;

public class RequestHandlerLevel1 implements RequestHandler {
	
	private RequestHandler handler;
	


	@Override
	public void handleRequest(Request request) {
      if(RequestType.LEVEL1.equals(request.getType())) {
    	  System.out.println("Request Handle by Level 1 Handler");
      }else {
    	  handler.handleRequest(request);
      }
      
	}

	@Override
	public void nextHandler(RequestHandler handler) {
		this.handler=handler;
		
	}

}
