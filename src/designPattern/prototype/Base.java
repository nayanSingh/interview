package designPattern.prototype;

public abstract class Base implements Cloneable {
	
	 abstract int getWidth();
	 abstract int getHeight();
	
	protected Object cloneMethod() throws CloneNotSupportedException {
		return super.clone();
	}

}
