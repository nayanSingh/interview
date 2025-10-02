package package2;

import package1.ParentClass;

public class SubClassOfAnotherPackage extends ParentClass {
	public static void main(String arg[]) {
		SubClassOfAnotherPackage p = new SubClassOfAnotherPackage();
		 //p.displayDefault();// not visible outside Package
		//p.displayPrivate();// not visible private
	p.displayProtected();
		p.displayPublic();
		

	}
}