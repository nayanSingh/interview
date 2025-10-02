package exception;

public class EO1 {

	public static void main(String[] args) {

		try {
			System.out.println("Test");
			System.exit(0);
			return;
		} finally {

			System.out.println("Test1");

		}

	}

}
