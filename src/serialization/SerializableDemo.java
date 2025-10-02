
package serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializableDemo {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		Dog d = new Dog();
		d.setName("Kalu");
		d.setAge(1);
		d.setPassword("Nayannnn");
		d.setActivity(new ExtraActivity());
		System.out.println(d);
		FileOutputStream f = new FileOutputStream("abc");
		ObjectOutputStream o = new ObjectOutputStream(f);
		o.writeObject(d);

		FileInputStream i = new FileInputStream("abc");
		ObjectInputStream oi = new ObjectInputStream(i);
		Dog dd = (Dog) oi.readObject();
		System.out.println(dd);
		// System.out.println(dd.getNumberOfLegs());

	}

}
