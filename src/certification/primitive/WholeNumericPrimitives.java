package certification.primitive;

public class WholeNumericPrimitives {

	public static void main(String[] args) {
		long num = 4242_434_344L;
		System.out.println(num);

		// Octal (0-7)
		int oct = 07;
		int firstOct = 010;// 8 decimal
		int seconOct = 022;// 18 decimal
		int sumOct = firstOct + seconOct;// 26 Decimal 32 Octal
		System.out.println("First " + firstOct + " Second " + seconOct);
		System.out.println("Decimal Sum :" + sumOct + " OctSum :" + Integer.toOctalString(sumOct));
		// Hexadecimal (0-9) &(A-F)
		int firstHex = 0xF;// 15 Decimal
		int seconHex = 0x1E;// 30 Decimal
		int sumHex = firstHex + seconHex;// 45 Decimal 2d hex
		System.out.println("First " + firstHex + " Second " + seconHex);
		System.out.println("Decimal Sum :" + sumHex + " Octal Sum :" + Integer.toHexString(sumHex));
	
		// Binary
		int firstBin = 0b1001;// 9 Decimal
		int secondBin = 0b0111;// 7 Decimal
	//	int thiredBin=0b2;
		int sumBin = firstBin + secondBin;// 16 Decimal 10000 binary
		System.out.println("First " + firstBin + " Second " + secondBin);
		System.out.println("Decimal Sum :" + sumBin + " Octal Sum :" + Integer.toBinaryString(sumBin));
	
	}

}
