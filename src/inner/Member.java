package inner;

public class Member {
	
	private static int number=50;
	
	  static class Inner{
		public void get(){
			System.out.println(number);
		}
	}
	
	public static void main(String agr[]){
		Member.Inner in= new Member.Inner();
		in.get();
	}

}
