package companyProgram.coforge;

import java.util.Arrays;
import java.util.Comparator;

//Find the max length of the sub-string before and after 2 semicolons.
//Input: String s = “test;sample;abc;xyz;data”;
//Sub strings
//             s[0]->test;sample;abc    - length-15
//             s[1]->sample;abc;xyz     - length-14
//             s[2]->abc;xyz;data          - length-12
//Output: test;sample;abc
public class SubStringLenght {

	public static void main(String[] args) {
		String s = "test;sample;abc;xyz;data";
		String[] split = s.split(";");
		System.out.println(split);
		String arr[] = new String[split.length - 2];
		for (int i = 0; i < arr.length; i++) {
			String subString = split[i];
			for (int j = i + 1; j <= i + 2; j++) {
				subString = subString + ";" + split[j];
			}
			arr[i] = subString;

		}
		System.out.println(arr);

		System.out.println(Arrays.asList(arr).stream().max(Comparator.comparingInt(String::length)).get());

	}

}
