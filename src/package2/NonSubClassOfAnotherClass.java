package package2;
import package1.ParentClass;
public class NonSubClassOfAnotherClass {
	public static void main(String arg[]) {
		ParentClass p = new ParentClass();
		// p.displayDefault(); not visible outside Package
		//p.displayProtected(); not visible
		p.displayPublic();

	}
}
