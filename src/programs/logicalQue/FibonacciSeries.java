package programs.logicalQue;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		System.out.println("Enter Starting First Number");
		Scanner s = new Scanner(System.in);
		int input1 = s.nextInt();
		System.out.println("Enter Starting Second Number");
		Scanner s2 = new Scanner(System.in);
		int input2 = s2.nextInt();
		System.out.println("Enter Size of fibonacci Series");
		Scanner s3 = new Scanner(System.in);
		int size = s3.nextInt();
		//

		createSeries(input1, input2, size);
	}

	private static void createSeries(int input1, int input2, int size) {
		int result=0;
		System.out.print(input1 + "," + input2);
		for(int i=0;i<=size-2;i++){
			result=input1+input2;
			System.out.print(","+result);
			input1=input2;
			input2=result;
		}
		
		

	}

}
