package dataStructure.search;

//Array must be sorted for binary search
//Need to calculate left right and middle index of array
//Middle =(left+right)/2
//If middle< searchNumber then left=middle+1 and right will be same
//If middle> searchNumber then right=middle-1 and left will be same
//left should not be greater then right
public class BinarySearch {
	public static void main(String[] args) {

		int[] arr = { 2, 4, 8, 12, 18, 22, 40, 55, 65, 81, 96 };
		int x = 81;
		int n = arr.length;
		int index = binarySearch(arr, 0, n - 1, x);
		if (index == -1)
			System.out.println(x + ": is not found in array");
		else
			System.out.println(x + ": is prasent in array at index " + index);

	}

	public static int binarySearch(int[] arr, int l, int r, int x) {
		if (r >= l) {
			int mid = l + (r - l) / 2;// OR mid=l+r/2
			System.out.println("Mid " + mid);
			if (arr[mid] == x)
				return mid;

			if (arr[mid] > x)
				return binarySearch(arr, l, mid - 1, x);
			else
				return binarySearch(arr, mid + 1, r, x);
		}
		return -1;
	}

}
