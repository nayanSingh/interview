package companyProgram;

public class SwepString {
	
	public static void main(String[] args) {
		String s1 = "Nayan";
		String s2 = "Interview";

//		s2=s2+" "+ s1;
//
//		s1=s2.split(" ")[0];
//		s2=s2.split(" ")[1];
		
		s1=s1+s2;
		s2=s1.substring(0,(s1.length()-s2.length()));
        s1=s1.substring(s2.length());

		 System.out.println(s1+ " "+  s2);
	}

}
