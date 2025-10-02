package certification.primitive;

public class DecimalNumberPremitives {
	
	public static void main(String[] args) {
		 
		float myNumber=12.5F;
		//double before=10_.25;//does not compile
		//double after=10._25;//does not compile
		//double first=_10.25;//does not compile
		//double before=10.25_;//does not compile
		double myDouble=2.54;
		double myDouble2=2.54f;
		double anotherDouble=2.54D;// d is optional
		double scientific=5.000125E03;
		double scientific2=5.000125E3;
		double mydouble3=5000.125;
		System.out.println("scientific  "+ scientific);
		System.out.println("scientific2 "+ scientific2);
		System.out.println("mydouble3   "+ mydouble3);
		
		double hexpi=0x1.91eb851eb851fp1;// p indicate hexadecimal floating point number
		System.out.println("hexpi "+ hexpi);
	}

}
