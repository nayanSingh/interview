package companyProgram;

public class Quesscorp {
	
	public static void main(String[] args) {
		String a="abc";
		String b="abc";
		String c=new String("abc");
		System.out.println(a==b);//    T/F 
		System.out.println(a.equals(c));//    T/F 
		System.out.println(a==c);// T/F
	}

}
