package genrerics;

public class GenericType<T,T2> {

	private T t;

	public T getT() {
		return t;
	}

	public void setT(T t) {
		this.t = t;
	}
	

	public static void main(String arg[]) {
		
   GenericType<Hello,Hello> generic=new GenericType<Hello,Hello>();
   generic.setT(new Hello());
   System.out.println(generic.getT().getSay());
	}

}
