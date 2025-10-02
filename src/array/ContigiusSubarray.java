package array;
// for array {1,2,3}
//Below index range and value->  
//  i    j   values
//  0    0   1
//  0    1   1 2
//  0    2   1 2 3
//  1    1   2
//  1    2   2 3
//  2    2
//
//
//

 
public class ContigiusSubarray {
	
	public static void main(String[] args) {
		
		int [] arr= {1,2,3};
		int n=arr.length;
		for(int i=0;i<=n-1;i++) {
			for(int j=i;j<=n-1;j++) {
				System.out.println();
				for(int k=i;k<=j;k++) {
					System.out.print(arr[k]+" ");
				}
				
			}
		}
		
	}

}
