package dataStructure.sort;
// Bubble Sort
public class BubbleSort1 {

	public static void main(String[] args) {

		int [] arr= {5,1,2,4,8,0};
		int n=arr.length;
		
		for(int i=0;i<n-1;i++) {
			int flag=0;
			for(int j=0;j<n-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					flag=1;
				}
				
			}
			print(arr);
			if(flag==0)
				break;
			
		}
//		for(int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
//		}
	
	}
	
	private static void print(int [] arr) {
		System.out.println();
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+",");
		}	
	}

}
