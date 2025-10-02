package testString;

public class EmutableMain {
	public static void main(String arg[]) {
		Employee e = new Employee("PanCard");

		System.out.println(e.getPancardNumber());
		String s=e.getPancardNumber();
		s="abc";
		System.out.println(s);
	}

}
