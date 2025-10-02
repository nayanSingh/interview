package hackerRank;

import static java.util.stream.Collectors.toList;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Result {

	/*
	 * Complete the 'hourglassSum' function below.
	 *
	 * The function is expected to return an INTEGER. The function accepts
	 * 2D_INTEGER_ARRAY arr as parameter.
	 */

	public static int hourglassSum(List<List<Integer>> arr) {
		int maxsum = -9;
		for (int i = 0; i < arr.size() - 2; i++) {
			for (int j = 0; j < arr.size() - 2; j++) {
				int sum = arr.get(i).get(j) + arr.get(i).get(j + 1) + arr.get(i).get(j + 2) 
						+ arr.get(i + 1).get(j + 1)
						+ arr.get(i + 2).get(j) + arr.get(i + 2).get(j + 1) + arr.get(i + 2).get(j + 2);
				if (sum > maxsum)
					maxsum = sum;
			}
		}
		return maxsum;
	}

}

public class Solution {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int arr[][] = new int[6][6];
		for (int i = 0; i < 6; i++){
		    for (int j = 0; j < 6; j++){
		        arr[i][j] = in.nextInt();
		    }
		}

		int maxSum = Integer.MIN_VALUE;
		System.out.println("Min Value "+maxSum);
		for (int i = 0; i < 4; i++) {
		    for (int j = 0; j < 4; j++) {
		        int sum = arr[i    ][j] + arr[i    ][j + 1] + arr[i    ][j + 2]
		                                + arr[i + 1][j + 1]
		                + arr[i + 2][j] + arr[i + 2][j + 1] + arr[i + 2][j + 2];
		        if (maxSum < sum) {
		            maxSum = sum;
		        }
		    }
		}
		System.out.println(maxSum);
	}
}

