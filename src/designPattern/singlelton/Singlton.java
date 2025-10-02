package designPattern.singlelton;

public class Singlton {

	private static Singlton obj;

	private Singlton() {

	}

	// Incorrect

//	public static Singlton getInstance() {
//		if (obj == null) {
//			obj = new Singlton();
//		}
//		return obj;
//	}

	// Correct but not recomonded
//	public static synchronized Singlton getInstance() {
//		if(obj==null) {
//			obj=new Singlton();
//		}
//		return obj;
//	}

	//Incorrect
//	public static Singlton getInstance() {
//		if(obj==null) {
//			synchronized(Singlton.class) {
//			obj=new Singlton();
//			}
//		}
//		return obj;
//	}
	// Correct
	public static Singlton getInstance() {
		if (obj == null) {
			synchronized (Singlton.class) {
				if (obj == null) {
					obj = new Singlton();
				}
			}
		}
		return obj;
	}

}
