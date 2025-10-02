package encapsulation;

public class Main {
  public static void main(String arg[]){
	  FullyEncpsulated f=new FullyEncpsulated();

	  f.setName("Nayan");
	 // f.name="fhd"; //if name of FullyEncpsulated object is public the we change the value of name
	  System.out.println(f.getName());
  }
}
