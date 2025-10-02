package rough;

public class Ambiguity {
	
	public void sum(int a,long b){
		System.out.println("a is executed");
	}
	public void sum(long a,int b){
		System.out.println("a is executed");
	}
	public static void main(String arg[]){
		Ambiguity a=new Ambiguity();
		a.sum(20, 20);//The method sum(int, long) is ambiguous for the type Ambiguity
	}

}
