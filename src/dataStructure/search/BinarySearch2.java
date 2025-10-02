package dataStructure.search;


// Array must be sorted for binary search
//Need to calculate left right and middle index of array
// Middle =(left+right)/2
//If middle< searchNumber then left=middle+1 and right will be same
//If middle> searchNumber then right=middle-1 and left will be same
//left should not be greater then right

public class BinarySearch2 {
	
	public static void main(String[] args) {
		int []arr= {2,4,8,12,18,22,40,55,65,81,96};
		int x=18;
		int n=arr.length;
		int index=binarySearch(arr, 0, n-1, x);
		if(index==-1)
			System.out.println(x+ " Number not found");
		else
			System.out.println(x+" Number number found at index "+index);
		
		
	}
	
	private static int binarySearch(int [] arr,int l,int r,int x) {
		
		while(l<=r) {
			int m=(l+r)/2;
			if(arr[m]==x)
				return m;
			else if(arr[m]<x)
				l=m+1;
			else
				r=m-1;
		}
		return -1;
	}

}
