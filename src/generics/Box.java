package generics;

public class Box<T> {
	
	T container;
	
	Box(T container){
		this.container=container;
	}
	
	Box(){
	}
	
	public T getValue() {
		return this.container;
	}
	
	

}
