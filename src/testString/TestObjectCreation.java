package testString;

public class TestObjectCreation {
	public static void main(String arg[]) {
		final String S1 = "job";//Create In SCP only and Reference  to s1
		final String S2 = "seeker";//Create In SCP only and Reference  to s2
		String S3 = S1.concat(S2);//"jobseeker" will create in Heap and try to create "seeker" constant in scp but it is already available in SCP

		String S4 = "jobseeker";//Create In SCP only and Reference  to s4
		System.out.println(S3 + "=" + S4);// S3 value "jobseeker" in Heap and S4 value "jobseeker" in SCP
		System.out.println(S3 == S4); // Output will be false because it compare memory reference which is different for both
		System.out.println(S3.hashCode() == S4.hashCode());// Output will be true because hashcode will same for value "jobseeker" because hashcode logic will same for both

	}
}
