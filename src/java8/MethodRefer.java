package java8;

public class MethodRefer {

	public static int refer(int a,int b) {
		System.out.println("Class method");
		return a+b;
	}

	public static void main(String[] args) {
		ReferInterFace a = MethodRefer::refer;
		System.out.println(a.referMethod(10,30));
		
		ReferInterFace referInterFace=(i1,i2)->i1+i2;
		System.out.println(referInterFace.referMethod(100, 200));
				
	}
}
