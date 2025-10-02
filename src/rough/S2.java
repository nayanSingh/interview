package rough;

public class S2 {
	
		  void m(S2 obj){
		  System.out.println(obj);
		  }
		  void p(){
		  m(this);
		  }
		  
		  public static void main(String args[]){
		  S2 s1 = new S2();
		  s1.p();
		  System.out.println(s1);
		  }
		}


