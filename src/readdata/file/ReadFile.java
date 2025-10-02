package readdata.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) throws IOException {
	
	  //// Method 1
		FileReader fileReader = new FileReader("D:/company.txt");
		BufferedReader br = new BufferedReader(fileReader);
		String line;
		while ((line = br.readLine()) != null) {
			System.out.println(line);
		}
		fileReader.close();
		br.close();
		
		//// Method 2
		Scanner s=new Scanner(new File("D:/company.txt"));
		while(s.hasNextLine()) {
			System.out.println(s.nextLine());
		}
		s.close();

	}

}
