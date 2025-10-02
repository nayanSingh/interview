package companyProgram.coforge;

//We have a student list contains 3 sections (first year, second year, third year). With this list
//we should form a group and the group size is 3.
//Each group contains at least 2 section people. Find the total possible group form count.
//
//Input:    student(2,2,2)   
//Output: count 2
//          
//Input:   student(0,2,4)
//Output: count 2
//
//Input:   student(0,2,2)
//Output: count 1
//
//Input:   student(1,1,6)
//Output: count 1
//          
//Input:   student(0,0,6)
//Output: count 0 (bcoz at least 2 sections needed)OFS

public class StudentFormGroupCount2 {

	public static void main(String[] args) {

		System.out.println("Group will form formed 2 for (2, 2, 2) input , And Result is -> "+student(2, 2, 2));
		System.out.println("Group will form formed 2 for (0, 2, 4) input , And Result is -> "+student(0, 2, 4));
		System.out.println("Group will form formed 1 for (0, 2, 2) input , And Result is -> "+student(0, 2, 2));
		System.out.println("Group will form formed 1 for (1, 1, 6) input , And Result is -> "+student(1, 1, 6));
		System.out.println("Group will form formed 0 for (0, 0, 6) input , And Result is -> "+student(0, 0, 6));
	}

	private static int student(int section1Size, int section2Size, int section3Size) {

		int groupCount = 0;
		while ((section1Size > 0 && section2Size > 0 && section3Size > 0) || (section1Size > 0 && section2Size > 0)
				|| (section1Size > 0 && section3Size > 0) || (section2Size > 0 && section3Size > 0)) {
			int divident = (int) (section1Size + section2Size + section3Size) / 3;
			if (divident > 1) {
				groupCount++;
				if (section1Size != 0) {
					section1Size--;
				}
				if (section2Size != 0) {
					section2Size--;
				}
				if (section3Size != 0) {
					section3Size--;
				}
			} else {
				groupCount = groupCount + divident;
				break;
			}
		}

		return groupCount;
	}

}
