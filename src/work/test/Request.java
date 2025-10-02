package work.test;

public class Request {
	
	public enum RequestType{LEVEL1,LEVEL2,LEVEL3,LEVEL4}
	
	private RequestType type;

	public RequestType getType() {
		return type;
	}

	public void setType(RequestType type) {
		this.type = type;
	}
	
	

}
