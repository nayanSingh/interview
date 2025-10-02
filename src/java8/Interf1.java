package java8;

public interface Interf1 {
	
	void run();
	
	public default void show(){
		System.out.println("Interface 1 default Method");
	}

}
