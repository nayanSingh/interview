package programs;


public class TestCharCount2 {
	public static void main(String[] args) {
		String s = "aaabbaccdddd";
		// output =a3b2a1c2d3
		String [] arr=s.split("");
		int count =1;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i].equals(arr[i+1])) {
				count++;
			}else {
				System.out.print(arr[i]+count);
				count=1;
			}
		}
		System.out.print(arr[arr.length-1]+count);
	}
	
}
