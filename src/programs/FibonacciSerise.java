package programs;

import java.util.Scanner;
// Sum of previous to digit will be result of next 3rd disit
public class FibonacciSerise {
	public static void main(String arg[]) {
		System.out.println("Enter Length of serise");
		Scanner s = new Scanner(System.in);
		int length = s.nextInt();
		System.out.println("Enter First number");
		Scanner s1 = new Scanner(System.in);
		int first = s1.nextInt();
		System.out.println("Enter Second number");
		Scanner s2 = new Scanner(System.in);
		int second = s2.nextInt();
		System.out.print(first + "," + second);
		/// Method 1
//		for (int i = 1; i <= length-2; i++) {
//			int sum = first + second;
//			System.out.print("," + sum);
//			first = second;
//			second = sum;
//		}
		///Method 2
		int i=1;
		while(i<=length-2) {
			int sum=first+second;
			first=second;
			second=sum;
			System.out.print("," + sum);
			i++;
		}
	}
}
