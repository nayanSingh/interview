package rough;

import java.io.BufferedInputStream;
import java.io.FileInputStream;

public class FISB {
	public static void main(String a[])
	{
		try{
		FileInputStream in=new FileInputStream("E:/TESTCODE/nayan.txt");
		BufferedInputStream bs=new BufferedInputStream(in);
		int x;
		while((x=bs.read())!=-1)
		{
			System.out.print((char)x);
			Thread.sleep(20);
		}
		}
		catch(Exception e){
			System.out.println(e);
		}
		
	}

}
