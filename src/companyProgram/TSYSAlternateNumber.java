package companyProgram;

import java.util.Arrays;
//Print Alternate +ve and -ve number
public class TSYSAlternateNumber {
	
	public static void main(String[] args) {
		Integer []arr=new Integer[] {-1, 2, -3, 4, 5, 6, -7, 8, 9};
		///output -79-38-16254
		
		
	   Arrays.sort(arr);

	int count=0;
	int count1=arr.length-1;
	for (int i = 0; i <= arr.length - 1; i++) {
		if (i == 0 || i % 2 == 0) {
			System.out.print(arr[count]);
			count++;
		} else {
			System.out.print(arr[count1]);
			count1--;
		}

	}
		
	}

}
