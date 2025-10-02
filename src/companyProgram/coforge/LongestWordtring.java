package companyProgram.coforge;

import java.util.Arrays;

//Return longest word from the string
public class LongestWordtring {
	
	public static void main(String[] args) {
		System.out.println(longestSubString("Return longest substring from the string"));
	}
	
	public static String longestSubString(String str) {
		
		return Arrays.asList(str.split(" ")).stream().max((s1,s2)->s1.length()>s2.length()?1:(s1.length()<s2.length()?-1:0)).get();
	}

}
