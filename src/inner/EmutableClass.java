package inner;

public class EmutableClass {
	private String a;

	public EmutableClass(String a) {
		this.a = a;
	}
	
	public EmutableClass() {
		this.a = "Default";
	}

	public String getA() {
		return this.a;
	}
	
	public static void main(String[] args) {
		EmutableClass en=new EmutableClass("Nayan");
		System.out.println(en.a);
	}

}
