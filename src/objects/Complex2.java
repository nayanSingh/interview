package objects;

public class Complex2 {

	private double re, im;

	public Complex2(double re, double im) {
		this.re = re;
		this.im = im;
	}

	// Overriding equals() to compare two Complex objects

	public boolean equals(Object o) {
		System.out.println(o);
		System.out.println(this);
		// If the object is compared with itself then return true
		if (o == this) {
			return true;
		}

		// Check if o is an instance of Complex or not "null instanceof [type]"
		// also
		// returns false

		if (!(o instanceof Complex2)) {
			return false;
		}

		// typecast o to Complex so that we can compare data members
		Complex2 c = (Complex2) o;

		// Compare the data members and return accordingly
		return Double.compare(re, c.re) == 0 && Double.compare(im, c.im) == 0;
	}

}
