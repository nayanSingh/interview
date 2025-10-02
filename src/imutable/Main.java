package imutable;

public class Main {
	public static void main(String[] args) {
		
          ImmutableClass i=new ImmutableClass("Nayan",new Address("Ghaziabad"));
          System.out.println(i);
          i.getAddress().setCity("Noida");
          System.out.println(i);
          
	}
}
