package work;

import java.util.Scanner;

public class TestArm {
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int num=s.nextInt();
		int tempNum=num;
		int armNum=0;
		while (num!=0) {
		int	r=num%10;
		int n=num/10;
		armNum=armNum+(r*r*r);
		num=n;
			
		}
		if(tempNum==armNum)
			System.out.println(tempNum +" is arm number");
		else
			System.out.println(tempNum +" is not arm number");
	}

}
