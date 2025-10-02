package work.test;

import work.test.Request.RequestType;

public class RequestHandlerLevel2 implements RequestHandler {
	
	private RequestHandler handler;
	


	@Override
	public void handleRequest(Request request) {
      if(RequestType.LEVEL2.equals(request.getType())) {
    	  System.out.println("Request Handle by Level 2 Handler");
      }else {
    	  handler.handleRequest(request);
      }
      
	}

	@Override
	public void nextHandler(RequestHandler handler) {
		this.handler=handler;
		
	}

}
