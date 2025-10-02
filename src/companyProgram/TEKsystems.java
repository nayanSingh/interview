package companyProgram;
//https://leetcode.ca/2019-02-18-1176-Diet-Plan-Performance/
public class TEKsystems {
	
	public static void main(String[] args) {
		System.out.println(getTotalCarories(0, 0, 0, 0, null));
	}
	
	public static int getTotalCarories(int input1,int input2,int input3,int input4,int [] input5) {
		
//		int []calories = {1,2,3,4,5};
//		int lower = 3;
//		int upper = 3;
		
		int []calories = {3,2};
		int lower = 2;
		int upper = 1;
		int count=0;
		for(int i=0;i<calories.length;i++) {
			int calori=calories[i];
			if(calori<lower)
				count--;
			else if(calori>upper)
				count ++;
		}
		return count;
	}

}
