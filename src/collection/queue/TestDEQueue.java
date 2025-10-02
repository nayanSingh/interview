package collection.queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TestDEQueue {

	public static void main(String[] args) {
		List<Integer> clientReq = Arrays.asList(1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 11,
				11, 11, 11);
		int n = 27;

		Deque<Integer> dequeIn3Sec = new ArrayDeque<Integer>(clientReq);
		Deque<Integer> dequeIn10Sec = new ArrayDeque<Integer>();
		Deque<Integer> dequeIn1Min = new ArrayDeque<Integer>();
		System.out.println(dequeIn3Sec.removeFirst());
//		
//  int drop=0;
//		for(int i=1;i<n;i++) {
//			
//			while(i<=3) {
//				dequeIn3Sec.
//			}
//			
//		}
		
		Map<Integer, Long> map = clientReq.stream().collect(Collectors.groupingBy(e->e,Collectors.counting()));
		
		System.out.println(map);
		int drop=0;
		Integer collect = map.entrySet().stream().filter(e->e.getValue()>3).map(e->e.getValue()-3).collect(Collectors.summingInt(e->e.intValue()));
		
		IntStream.range(0, 10).map(i->map.get(i))
		
		
		
		
		
		
		int[] requestTime = { 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 7, 11, 11, 11, 11 };
		System.out.println(ThrottlingGateway1(n, requestTime));

		// 1Sec - 3 Drop
		// 10Sec - 23 Request - 3 Drop
		// 10Second

	}

	public static int ThrottlingGateway(int n, int[] requestTime) {
		int cnt = 0;
		for (int i = 0; i < n; i++) {
			if (i > 2 && requestTime[i] == requestTime[i - 3]) {
				cnt++;
			} else if (i > 19 && requestTime[i] - requestTime[i - 20] < 10) {
				cnt++;
			} else if (i > 59 && requestTime[i] - requestTime[i - 60] < 60) {
				cnt++;
			}
		}
		return cnt;
	}

	public static int ThrottlingGateway1(int n, int[] requestTime) {
		int drop = 0;
		for (int i = 0; i < n; i++) {
			if (i > 2 && requestTime[i] == requestTime[i - 3]) {
				drop++;
			} else if (i > 19 && requestTime[i] - requestTime[i - 20] < 10) {
				drop++;
			} else if (i > 59 && requestTime[i] - requestTime[i - 60] < 60) {
				drop++;
			}
		}
		return drop;
	}

}
