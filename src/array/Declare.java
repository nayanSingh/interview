package array;

public class Declare {
  public static void main(String[] args) {
	
	  int[]arr=new int[5];
	  Integer[]arr3=new Integer[5];
	  int[]arr1={2,7,3,9,0,2};
	  int[]arr2=new int[]{2,7,3,9,0,2};
	  System.out.println(arr1.length);
	  arr[0]=5;
	  System.out.println(arr1[1]);
	  
	  System.out.println("array 2:"+arr2.length);
	  System.out.println("array 2:"+arr2[3]);
	  int[][]ma1={{123},{456},{123}};
	  for(int[] i:ma1){
		  for(int j:i){
			  System.out.print(j);
		  }
		  System.out.println();
	  }
}
}
