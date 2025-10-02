package work.test;

public interface RequestHandler {
	
	
	void handleRequest(Request request);
	
	void nextHandler(RequestHandler handler);
}
