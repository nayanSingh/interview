package java8.functionalinterface;

@FunctionalInterface
public interface ParentInterface {
  public void m1();
}
@FunctionalInterface
 interface ChildInterface extends ParentInterface{
	public void m1();
	
}
