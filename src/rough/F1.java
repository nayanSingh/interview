package rough;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class F1 {
	public static void main(String aa[]) throws InterruptedException
	{
		try
		{
			
		
		File f=new File("E:/TESTCODE/nayan.txt");
		Scanner in=new Scanner(f) ;
		while(in.hasNext())
		{
			System.out.println(in.next());
			Thread.sleep(20);
		}
		}
		catch(IOException e){System.out.println(e);}
	}

}
