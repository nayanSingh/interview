package companyProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CAI {

	public static void main(String[] args) {

		String s = "my name is nayan";

//output= "My aemn Is  aanny";

		String[] arr = s.split(" ");

		for (int i = 0; i < arr.length; i++) {
			String word = arr[i];
			String[] warr = word.split("");
			List<String> list = Arrays.asList(warr);
			Collections.sort(list);
			String str = "";
			for (String st : list) {
				str = str + st;
			}
			
			System.out.print(" "+str);

		}
		
		
	}

}
