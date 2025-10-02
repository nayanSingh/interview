package java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Stest1 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> marks=new ArrayList<Integer>();
		marks.add(30);
		marks.add(40);
		marks.add(60);
		marks.add(28);
		marks.add(50);
		marks.add(35);
		marks.add(32);
		
		System.out.println(marks);
		List<Integer> passed=marks.stream().filter(i->i>=35).collect(Collectors.toList());
		int totalPassed=(int) marks.stream().filter(i->i>=35).count();
		List<Integer> marks2=marks.stream().map(i->i+5).collect(Collectors.toList());
		int countFailed=(int)marks2.stream().filter(i->i<35).count();
		System.out.println(passed);
		System.out.println(totalPassed);
		System.out.println("Failed "+ countFailed);
		
		
	List<Integer>passWithGes=marks.stream().filter(i->i<35).collect(Collectors.toList()).stream().map(i->i+5).collect(Collectors.toList());
	System.out.println(passWithGes);
	
	int min=marks.stream().min((i1,i2)->(i1<i2)?-1:(i1>2)?1:0).get();
	System.out.println(min);
		
	}

}
