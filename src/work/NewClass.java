package work;

public class NewClass {
	
	public static void main(String[] args) throws InterruptedException {
		for(int i=0;i<10;) {
			i=i++;//assign old value to i which is always 0
			System.out.println("Hello World "+ i);
			Thread.sleep(1000);
			
		}
	}

}
