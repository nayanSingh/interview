package programs;

import java.util.Scanner;

public class OddEvenWithoutModule {
	
	private boolean method1(int num) {
		boolean even=true;
		for(int i=1;i<=num;i++)
			even=!even;
		return even;
	}
	
	private boolean method2(int num) {
		return (num/2)*2==num;
	}
	
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int num=s.nextInt();
		OddEvenWithoutModule obj=new OddEvenWithoutModule();
		if(obj.method2(num)&&obj.method2(num))
			System.out.println("Even");
		else
			System.out.println("Odd");
		
	}

}
