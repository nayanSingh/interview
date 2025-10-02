package package1;

 public class ParentClass {

	void displayDefault(){
		System.out.println("Welcome in displayDefault() method");
		
	}
	
	public void displayPublic(){
		System.out.println("Welcome in  displayPublic() method");
		
	}
	protected void displayProtected(){
		System.out.println("Welcome in   displayProtected() method");
		
	}
	
	private void displayPrivate(){
		System.out.println("Welcome in  displayPrivate() method");
		
	}
	public static void main(String arg[]){
		
		ParentClass p=new ParentClass();
		p.displayPrivate();
		p.displayDefault();
		p.displayPublic();
	    p.displayProtected();
		
	}

}
