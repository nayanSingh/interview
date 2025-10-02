package programs;

import java.util.stream.IntStream;

//Sequence sum of integer i to j and j to K
//i=3 ,j=8 ,k=3
//output 3+4+5+6+7+8+7+6+5+4+3=56
public class SequenceSum {
	
	public static void main(String[] args) {
		//int i=3,j=8,k=3;
		int i=0,j=5,k=-1;
		
		int sum =IntStream.range(i, j+1).sum()+IntStream.range(k, j).sum();
		System.out.println(sum);
		
//		IntStream.range(i, j+1).forEach(System.out::print);
//		System.out.println();
//		IntStream.range(k,j).forEach(System.out::print);
		
	}

}
