package readdata.fileHandling;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;



public class FIS {


	public static void main(String aa[]) throws IOException
	
	{
		
	
			FileInputStream in =new FileInputStream("E:/TESTCODE/nayan.txt");
			FileOutputStream o=new FileOutputStream("E:/TESTCODE/RAVI.TXT");
		    BufferedInputStream bi=new BufferedInputStream(in);
		    int x;
		    while((x=bi.read())!=-1)
		    {
		    	o.write(x);
		    	System.out.print((char)x);
		    }
		    
		    
		
	}

}
