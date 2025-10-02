package work;

public class Testing {

	public static void main(String arg[]) {
		final String S1="job";
		final String S2="seeker";
		String S3=S1.concat(S2);
		
		String S4="jobseeker";
		System.out.println(S3+"="+S4);//S3 will be in Heap and S4 will be in SCP
		System.out.println(S3==S4); // Output 1
		System.out.println(S3.hashCode()==S4.hashCode());// Output 2
		

	}

}
