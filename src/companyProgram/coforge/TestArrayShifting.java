package companyProgram.coforge;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//Given an array  int[] a={1,2,3,1,1,2,2,1,3,2,1}   
//Move all the 1's to the left, without changing the order of other elements . 
//Output :: {1,1,1,1,1,2,3,2,2,3,2}
public class TestArrayShifting {

	public static void main(String[] args) {
		Integer[] arr = new Integer[] { 1, 2, 3, 1, 1, 2, 2, 1, 3, 2, 1 };
		System.out.println(arr.length);

//Method 1		
//		System.out.println(Stream.concat(Arrays.asList(arr).stream().filter(e -> e == 1),
//				Arrays.asList(arr).stream().filter(e -> e != 1)).collect(Collectors.toList()));

		// Method 2
		int oneLastIndex=-1;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i]==1)
				oneLastIndex++;
			if (arr[i] != 1) {
				for (int j = i+1; j <arr.length; j++) {// for found 1 if arr[i]!=1 . So that we can add 1 where arr[i]!=1 and shift all element in next loop
					if(arr[j]==1) {
						for (int k = j-1; k >i; k--) {//Shift all elements 1 bit after found arr with element 1
							arr[j]=arr[k];
						}
						arr[oneLastIndex+1]=1;/// After shift put 1 at vacant place
						oneLastIndex++;
						i++;
						break;
					}

				}
			}
		}
		System.out.println(arr.length);
		Arrays.asList(arr).forEach(System.out::print);
	}

	// Method 3

//		int[] arr1 = new int[arr.length];
//		int countOfOne = (int) Arrays.stream(arr).filter(i-> i == 1).count();
//		int startIndex = 0;
//		for (int i : arr){
//		    if(i ==1){
//		        arr1[startIndex] = i;
//		        startIndex++;
//		    }else {
//		        arr1[countOfOne] = i;
//		        countOfOne++;
//		    }
//		}
//
//		IntStream.of(arr1).forEach(System.out::print);
//	}

}
