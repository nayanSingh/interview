package certification.staticImport;
import static java.lang.Math.*;
//import static java.lang.Math.PI;
//import static java.lang.Math.min;
import static java.lang.System.out;
public class StaticImportTest {
	
	public static void main(String[] args) {
	     out.println(PI);
		 out.println(Math.min(10, 20));
		 out.println(min(10, 20));
		 System.out.println();
	}

}
