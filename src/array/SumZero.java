package array;

//Given an integer array, check if it contains a subarray having zero-sum.
//Input:  { 3, 4, -7, 3, 1, 3, 1, -4, -2, -2 }
///Output: Subarray with zero-sum exists

//{ 3, 4, -7 }{ 4, -7, 3 }{ -7, 3, 1, 3 }{ 3, 1, -4 }{ 3, 1, 3, 1, -4, -2, -2 }{ 3, 4, -7, 3, 1, 3, 1, -4, -2, -2 }
public class SumZero {

	public static void main(String[] args) {
		int[] nums = { 3, 4, -7, 3, 1, 3, 1, -4, -2, -2 };

		System.out.println(subArrayWithZeroSum(nums));
	}

	private static boolean subArrayWithZeroSum(int[] nums) {
		for (int i = 0; i < nums.length; i++) {

			for (int j = i + 1; j < nums.length - 1; j++) {
				int sum = nums[i];
				for (int k = j; k < nums.length; k++) {
					sum = sum + nums[k];
					if (sum == 0) {
						return true;
					}
				}
			}
		}
		return false;
	}

}
