package garbage;

public class GCollection {
	public final String name="Nayan";
	public static void main(String[] args) {
		GCollection g1=new GCollection();
		GCollection g2=new GCollection();
		System.out.println(g1.name);
		g2=null;
		System.gc();
		//System.out.println(g2.name);
	}
	
	@Override
	protected void finalize() throws Throwable {
		
		System.out.println("Garbage collection call");
		System.out.println(this.name);
	}

}
