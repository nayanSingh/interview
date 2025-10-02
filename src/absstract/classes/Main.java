package absstract.classes;

public class Main {
	
	public static void main(String arg[]){
		Super s=new SubClass();
		s.run();
		s.start();
		
		AbstractClass c=new AbstractClass() {
			
			@Override
			public void show() {
				System.out.println("good");				
			}
		};
		c.show();
	
	}

}
