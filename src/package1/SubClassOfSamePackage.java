package package1;

public class SubClassOfSamePackage extends ParentClass {
	 void subClassOfSamePackageDisplay(){
		 System.out.println("welcom to SubClassOfSamePackageDisplay");
	 }
	
	public static void main(String arg[]){
		SubClassOfSamePackage p=new SubClassOfSamePackage();
		p.displayDefault();
		p.displayProtected();
		p.displayPublic();
		//p.displayPrivate(); not visible private
		p.subClassOfSamePackageDisplay();
		
	}

}
