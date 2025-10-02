package componyProgram.iris;

public class Singleton {

	private static Singleton obj;
	
	private String url;

	private Singleton() {

	}

	public static Singleton getInstatnce() {
		if (obj == null) {
			System.out.println("Outside Synchronized Block");
			synchronized (Singleton.class) {
				System.out.println("Inside Synchronized Block outside null check");
				if (obj == null) {
					System.out.println("Inside Synchronized Block inside null check");
					obj = new Singleton();
					obj.setUrl("localhost:3306");
					System.out.println("Object Created");
				}
			}
		}
		return obj;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
	
	
	

}
