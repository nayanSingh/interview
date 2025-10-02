package work;

public class TestException {
	public static void main(String[] args) {
		
		try {
			throw new CustomExp("My custome Exception");
		} catch (CustomExp e) {
			System.out.println("Bolo");
			System.out.println(e);
		}catch(Exception e){
			System.out.println("Hello");
			System.out.println(e);
		}
	}

}
