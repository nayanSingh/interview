package java8;

public interface Interf2 {
	
	void run();
	
	public default void show(){
		System.out.println("Interface 2 default Method");
	}

}
