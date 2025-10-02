package companyProgram.coforge;

import java.util.Arrays;

//Given an integer array nums, rotate the array to the right by k steps, 
//where k is non-negative.
//Input: nums = [1,2,3,4,5,6,7], k = 3
//Output: [5,6,7,1,2,3,4]
public class RotateArray {

	public static void main(String[] args) {

		Integer[] nums = { 1, 2, 3, 4, 5, 6, 7 };
		int k = 2;
		/// Method 1 Actual Rotation of array
//		for (int i = 0; i < k; i++) {
//			int temp = nums[nums.length - 1];
//
//			for (int j = nums.length - 1; j > 0; j--) {
//				nums[j] = nums[j - 1];
//			}
//			nums[0] = temp;
//
//		}
//		System.out.println(nums.length);
//		Arrays.asList(nums).forEach(i -> System.out.print(i));

		/// Method 2
		int length = nums.length;
		for (int i = 0; i < length; i++) {

			if (i < k) {
				System.out.print(nums[length - k + i] + ",");
			} else {
				System.out.print(nums[i - k]+",");
			}

		}
	}
	
	

}
