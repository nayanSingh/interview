package genrerics;

public class LamddaExp {
	public static void main(String[] args) {

		  String something = "I am Lambda";
		Drawable d = System.out::println;
		d.draw(something);
	}
}
