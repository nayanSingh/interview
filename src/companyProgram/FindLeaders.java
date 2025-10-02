package companyProgram;
// If number is greater then all other next number then it will be leader
// Last number of array will always a leader because have not next number
public class FindLeaders {
	
	public static void main(String[] args) {
		int[] nums=new int[] {15,18,5,3,6,2};
		
		for(int i=0;i<nums.length;i++) {
			boolean leader=true;
			for(int j=i+1;j<=nums.length-1;j++) {
				if(nums[i]<nums[j]) {
					leader=false;
					break;
				}
			}
			if(leader)
				System.out.println(nums[i]);
		}
		
		///O(n2) means n square
		System.out.println();
		int max=nums[nums.length-1];
		///System.out.println(max);
		for(int i=nums.length-2;i>0;i--) {
			if(max<nums[i]) {
				max=nums[i];
				System.out.println(max);
			}
		}
	}
	
	

}
