package designPattern.singlelton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestSingleton {
	public static void main(String arg[]) throws CloneNotSupportedException, ClassNotFoundException {
		Early a=Early.getInstance();
		System.out.println(a);
		
		////////////////
//		Early  aa=(Early)a.clone(); // Prevented by override clone Method
//		System.out.println(aa);
		//////////////////////
		
		////////////////
		try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("abc"))) {
			objectOutputStream.writeObject(a);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("abc"))){
			Early aa=(Early)objectInputStream.readObject();
			  // implement readResolve method to prevent by serialize object
			System.out.println(aa);
		}catch(IOException ex) {
			ex.printStackTrace();
		}
		/////////////////////////
//		Lazy b=Lazy.getInstance();
//		System.out.println(b);
	
		
		
	}

}
