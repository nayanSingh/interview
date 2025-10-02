package rough;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FIS {
	public static void main(String aa[])throws IOException
	{
		FileInputStream fi=new FileInputStream("E:/TESTCODE/nayan.txt");
		FileOutputStream w=new FileOutputStream("E:/TESTCODE/ABC.TEX");
		
		int x;
		while((x=fi.read())!=-1)
		{    w.write(x);
			System.out.print((char)x);
			
			try{Thread.sleep(30);}
			catch(Exception e){
				System.out.println(e);
			}
		}
	}

}
