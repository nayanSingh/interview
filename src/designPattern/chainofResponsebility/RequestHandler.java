package designPattern.chainofResponsebility;

public interface RequestHandler {
	
	public void handleRequest(Request request);
	
	public void nextHandler(RequestHandler handler);

}
