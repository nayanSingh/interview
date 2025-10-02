package array;

public class SortAndRemoveLargeNumber {

	public static void main(String arg[]){
		int [] number={4,1,2,5,3};
		
		for(int i=0;i<number.length;i++){
			for(int j=i+1;j<number.length;j++){
				if(number[j]<number[i]){
					int temp=number[i];
					number[i]=number[j];
					number[j]=temp;
				}
			}
		}
		for(int i=0;i<number.length;i++){
			System.out.println(number[i]);
		}
	}

}
