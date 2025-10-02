package designPattern.singlelton;

import java.io.Serializable;

class Early implements Cloneable, Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 10L;
	private static Early obj = new Early();// Early, instance will be created at load
									// time

	private Early() {
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		throw new CloneNotSupportedException();
	}

	public static Early getInstance() {
		return obj;
	}

	public void doSomething() {
		// write your code
	}

	// implement readResolve method
	protected Object readResolve() {
		return obj;//call at deserialization time
	}
}
