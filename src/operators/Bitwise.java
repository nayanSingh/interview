package operators;

public class Bitwise {
 
	public static void main(String arg[]){
		int a=5; //0101
		int b=8; //1000
		System.out.println(a&b);//0000=0
		System.out.println(a|b);//1101=13
		System.out.println(a^b);//1101=13(same=0,diferent =1 in xor)
		
	}
}
