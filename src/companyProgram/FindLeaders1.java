package companyProgram;

import java.io.IOException;

public class FindLeaders1 {

	public static void main(String[] args) throws IOException {
		int[] nums = new int[] { 15, 18, 5, 3, 6, 2 };
		int length = nums.length;
		int leader = nums[length - 1];
		System.out.println(leader);
		for (int i = length - 2; i > 0; i--) {
			boolean isLeader = true;
			for (int j = i+1; j < length; j++) {
				if (nums[i] < nums[j]) {
					isLeader = false;
					break;
				}
			}
			if (isLeader) {
				System.out.println(nums[i]);
			}
		}
		System.out.println("////////");
		System.out.println(leader);
		for (int i = length - 2; i > 0; i--) {
			if(nums[i]>leader) {
				System.out.println(nums[i]);
				leader=nums[i];
			}
		}

	}

}
