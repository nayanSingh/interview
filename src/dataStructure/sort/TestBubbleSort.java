package dataStructure.sort;

public class TestBubbleSort {
	
	public static void main(String[] args) {
		int [] arr= {2,5,10,7,20,8};
		
		int n=arr.length;
		
		for(int i=0;i<n-1;i++) {
			
			for(int j=i;j<n-1-1;j++) {
				
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
				
				
			}
		}
		
		for(int i=0;i<n-1;i++) {
			System.out.println(arr[i]);
		}
		
	}

}
