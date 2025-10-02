package testString;

public class StringBufferTest {
	
	public static void main(String[] args) {
		
		StringBuffer sb=new StringBuffer("Nayan");
		StringBuffer sb1=new StringBuffer("Nayan");
		sb.equals(sb1);
		System.out.println(sb);
		System.out.println(sb1);
		sb.append("Singh");
		System.out.println(sb);
		System.out.println(sb1);
	}

}
