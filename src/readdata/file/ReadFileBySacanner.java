package readdata.file;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileBySacanner {
	public static void main(String a[]) throws FileNotFoundException {

		File file = new File("D:/file/test.txt");
		Scanner in1 = new Scanner(file);
		while (in1.hasNext()) {
			System.out.print("\t");
			System.out.print(in1.next());
		}

	}

}
