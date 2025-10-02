package java8.stream;

import java.util.ArrayList;
import java.util.List;

public class TestParallelStream {

	public static void main(String[] args) {
		int cores = Runtime.getRuntime().availableProcessors();
		System.out.println("Processors: "+cores);

		List<Integer> list = new ArrayList<>();
		long startTime = System.currentTimeMillis();
		for (int i = 0; i < 10000; i++) {
			list.add(i);
		}

		//Integer sum = list.stream().map(e -> (int) Math.sqrt(e)).map(e -> computationOperation(e)).reduce(0, Integer::sum);
		Integer sum = list.parallelStream().map(e -> (int) Math.sqrt(e)).map(e -> computationOperation(e)).reduce(0, Integer::sum);
		System.out.println(sum);
		long endTime = System.currentTimeMillis();
		System.out.println("Total Time taken: "+(endTime-startTime)/(1000)+" miliseconds");
	}

	private static Integer computationOperation(int number) {
		int sum=0;
		for (int i = 1; i < 3000000; i++) {
			int div = number/i;
			sum+=div;
		}
		return sum;
	}

}
