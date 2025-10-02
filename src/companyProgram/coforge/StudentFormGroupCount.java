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
//Output: count 0 (bcoz at least 2 sections needed)

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

enum Section {
	FIRST_YEAR, SECOND_YEAR, THIRED_YEAR
}

class Student {

	private String name;
	private Section section;

	public Student(String name, Section section) {
		this.name = name;
		this.section = section;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Section getSection() {
		return section;
	}

	public void setSection(Section section) {
		this.section = section;
	}

}

public class StudentFormGroupCount {

	public static void main(String[] args) {

		List<Student> students = new ArrayList<Student>();

		//students.add(new Student("John", Section.FIRST_YEAR));
		// students.add(new Student("Umrao", Section.FIRST_YEAR));

//		students.add(new Student("Pradeep", Section.SECOND_YEAR));
//		 students.add(new Student("Nikhil", Section.SECOND_YEAR));

		students.add(new Student("Khalil", Section.THIRED_YEAR));
		students.add(new Student("Mishel", Section.THIRED_YEAR));
		students.add(new Student("Khalil", Section.THIRED_YEAR));
		students.add(new Student("Mishel", Section.THIRED_YEAR));
		students.add(new Student("Khalil", Section.THIRED_YEAR));
		students.add(new Student("Mishel", Section.THIRED_YEAR));

		System.out.println(formGroupAndCount(students));
	}

	private static int formGroupAndCount(List<Student> student) {
		Map<Section, Long> sectionMap = student.stream()
				.collect(Collectors.groupingBy(Student::getSection, Collectors.counting()));
		System.out.println(sectionMap);

		Long section1Size = sectionMap.get(Section.FIRST_YEAR);
		if (section1Size == null)
			section1Size = (long) 0;
		Long section2Size = sectionMap.get(Section.SECOND_YEAR);
		if (section2Size == null)
			section2Size = (long) 0;
		Long section3Size = sectionMap.get(Section.THIRED_YEAR);
		if (section3Size == null)
			section3Size = (long) 0;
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
				groupCount = groupCount+divident;
				break;
			}
		}

		return groupCount;
	}

}
