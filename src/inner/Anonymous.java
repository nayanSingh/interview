package inner;

public class Anonymous {
	
	  Message m=new Message() {
			
		@Override
		void message() {
			System.out.println("Anonymous");
			
		}
	};
	
  public static void main(String[] args) {
	  Anonymous in=new Anonymous();
	  in.m.message();

}
}
