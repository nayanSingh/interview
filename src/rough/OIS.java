package rough;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class OIS {
	public static void main(String a[])
	{
		try{
		FileInputStream in=new FileInputStream("E:/TESTCODE/nayan.txt");
		ObjectInputStream oi=new ObjectInputStream(in);
		Object x;
		while((x=oi.readObject())!=-1)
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
