package designPattern.chainofResponsebility;

public class Level3RequestHandler implements RequestHandler{
	
	private RequestHandler nextHandler;

	@Override
	public void handleRequest(Request request) {
		if(request.preority==Preority.CRITICAl) {
			System.out.println("Request handle on level handler 3");
		}else if(nextHandler!=null){
			this.nextHandler.handleRequest(request);
		}else {
			System.out.println("Exceptional Request . It will be handle by uper level");
		}
		
	}

	@Override
	public void nextHandler(RequestHandler handler) {
      this.nextHandler=handler;		
	}

}
