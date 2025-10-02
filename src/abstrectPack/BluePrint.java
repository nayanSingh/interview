package abstrectPack;

public interface BluePrint {
	
	int a();
	void b();
	void c();
	default void d(){
		System.out.println("Default");
	}

}
