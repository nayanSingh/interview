package readdata.fileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class F1 {
	public static void main(String aa[]) throws IOException
	{
	FileInputStream in=new FileInputStream("E:/TESTCODE/nayan.txt");
	FileOutputStream ot=new FileOutputStream("E:/TESTCODE/out.txt", true);
	int x;
	while((x=in.read())!=-1)
	{
		ot.write(x);
		System.out.print((char)x);
		try {
			Thread.sleep(20);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
			
	}

}
