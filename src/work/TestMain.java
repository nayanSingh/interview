package work;

import java.util.Scanner;


public class TestMain {
  public static void main(String[] args) {
	  System.out.println("Enter any number to get fectorial of it");
	  int num=new Scanner(System.in).nextInt();
	  System.out.println(num);
	  int fact=fact(num);
	  System.out.println("Factorila of number "+num+ " is "+fact);
	
}
  
  public static int fact(int num) {
	  if(num==1)
		  return 1;
	  return num*fact(num-1);
	  
  }
  
  /// 5*fact(4)
  //5*4*fact(3)
  //5*4*3*fact(2)
  //5*4*3*2*fact(1);
}
