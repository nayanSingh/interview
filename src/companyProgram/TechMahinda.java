package companyProgram;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

// Find thired highest number for array
public class TechMahinda {
	
	
	public static void main(String[] args) {
		
		int[] arr= {12,19,17,2,18,20};
		
		for(int i=0;i<arr.length;i++) {
			
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(i==2) {
				System.out.println(arr[i]);
				break;
			}
		}
		
		
		///Java 8
List<int[]>	list=	Arrays.asList(arr).stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
System.out.println(list.get(0)[2]);
	}
	
	

}
