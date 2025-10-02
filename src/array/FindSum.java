package array;
//Given an unsorted integer array, find a pair with the given sum in it.
public class FindSum {
	
	
	public static void main(String[] args) {
		int[] nums = new int[]{8, 7, 2, 5, 3, 1};
		int target=10;
		
		for(int i=0;i<nums.length-1;i++) {
			
			for(int j=i+1;j<nums.length;j++) {
				if(nums[i]+nums[j]==target) {
					System.out.println(i+","+j);
				
			}
		}
	}
	}
}
