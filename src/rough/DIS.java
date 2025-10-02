package rough;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class DIS {
	public static void main(String a[])
	{
		try{
		FileInputStream in=new FileInputStream("E:/TESTCODE/nayan.txt");
		DataInputStream di=new DataInputStream(in);
		DataOutputStream dout=new DataOutputStream(new FileOutputStream("E:/nayan"));
		String x;
		while((x=di.readLine())!=null)
		{   dout.writeBytes(x);
			System.out.print(x);
			Thread.sleep(20);
		}
		}
		catch(Exception e){
			System.out.println(e);
		}
		
	}

}
