package exception;

public class ReturnFromBlock {
	public static void main(String[] args) {
		ReturnFromBlock b = new ReturnFromBlock();
		System.out.println(b.test());
	}

	public String test() {

		try {
			System.out.println("TRY");
			int a = 10 / 0;
			return "Return from try";
		} catch (Exception e) {
			System.out.println("CATCH");
			System.exit(0);
			return "Return from catch";
		} finally {
			System.out.println("FINALLY");
			return "Return from Finally";
		}
	}
}
