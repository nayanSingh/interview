package dataStructure.sort;

import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		Integer[] arr = new Integer[] { 10, 2, 15, 50, 3, 16 };
		
		for (int i = 0; i < arr.length; i++) {
			int swapCount=0;
			for (int j = 0; j < arr.length-i-1; j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swapCount++;
				}
			}
			if(swapCount==0)
				break;
		}
		Arrays.asList(arr).forEach(e->System.out.print(e+","));

	}

}
