package designPattern.chainofResponsebility;

public class Level2RequestHandler implements RequestHandler{
	
	private RequestHandler nextHandler;

	@Override
	public void handleRequest(Request request) {
		if(request.preority==Preority.INTERMEDIATE) {
			System.out.println("Request handle on level handler 2");
		}else if(nextHandler!=null){
			this.nextHandler.handleRequest(request);
		}
		
	}

	@Override
	public void nextHandler(RequestHandler handler) {
      this.nextHandler=handler;		
	}

}
