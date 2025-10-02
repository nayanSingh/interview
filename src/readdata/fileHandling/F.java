package readdata.fileHandling;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class F {
	public static void main(String aa[]) throws Exception
	{
		FileInputStream f=new FileInputStream("E:/TESTCODE/nayan.txt");
		int x;
		while((x=f.read())!=-1)
		{
			System.out.print((char)x);
		}
	}
	

}
