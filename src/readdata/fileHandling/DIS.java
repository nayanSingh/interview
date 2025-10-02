package readdata.fileHandling;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class DIS {

	  public static void main(String[] args) {
	   try
	   {
	     DataInputStream r = new DataInputStream(new FileInputStream("E:/TESTCODE/nayan.txt")); // anonymous object.
	     DataOutputStream w = new DataOutputStream(new FileOutputStream("E:/pawan1.txt")); 
	   	 String x;
	   	 while((x=r.readLine())!=null)
	   	 {
	   	   w.writeBytes(x+"\r\n"); // carriage return - carry the return pointer - line end pointer
	   	   System.out.println(x);
	   	   Thread.sleep(30);
	   	 }
	   	 w.close();
	   }catch(Exception ex) {System.out.println(ex);}
	  }

}
