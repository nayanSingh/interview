package testString;

public class SwapTowTowChar {

	public static void main(String[] args) {
		String str = "Completing";
		
		//First Method
		String[] ar = str.split("");
		for (int i = 0; i < ar.length; i++) {
			if (i % 2 == 0)
				System.out.print(ar[i + 1] + ar[i]);
		}
		
		System.out.println();
		//Second Method
		for(int i=0;i<str.length();i++){
			if(i%2==0)
				System.out.print(str.charAt(i+1)+""+str.charAt(i));
		}
	}
}
//oCpmelitgn