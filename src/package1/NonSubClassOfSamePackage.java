package package1;

public class NonSubClassOfSamePackage {
	
	public static void main(String arg[]){
		ParentClass p=new ParentClass();
		p.displayDefault();
		p.displayProtected();
		p.displayPublic();
		//p.displayPrivate(); not visible private
		
		
	}

}
