package programs;

//How to find all pairs on integer array whose sum is equal to given number?
public class PairSumArray {

	public static void main(String[] args) {
		int n=11;
      int [] ar={10,1,9,2,8,3,7,4};
      for(int i=0;i<ar.length;i++){
    	  for(int j=i+1;j<ar.length;j++){
    		  if(ar[i]+ar[j]==n){
    			  System.out.println("Pair is: "+ar[i]+" And "+ar[j]);
    		  }
    	  }
      }
	}
}
