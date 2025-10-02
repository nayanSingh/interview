package designPattern.singlelton;

public class Lazy {

	private static Lazy obj;

	private Lazy() {
	}

	public static Lazy getInstance() {
		if (obj == null) {// Double check
			synchronized (Lazy.class) {
				if (obj == null) {
					obj = new Lazy();// instance will be created at request time
				}
			}
		}
		return obj;
	}

	public void doSomething() {
		// write your code
	}
}
