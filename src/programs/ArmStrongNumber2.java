package programs;

import java.util.Scanner;
//Sum of every digit cube of a number is equal to that number
public class ArmStrongNumber2 {
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int num=s.nextInt();
		int tempNum=num;
		int armNum=0;
		while (num!=0) {
		int	r=num%10;
		int q=num/10;
		armNum=armNum+(r*r*r);
		num=q;
			
		}
		if(tempNum==armNum)
			System.out.println(tempNum +" is arm number");
		else
			System.out.println(tempNum +" is not arm number");
	}

}
