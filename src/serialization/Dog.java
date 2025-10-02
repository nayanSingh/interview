package serialization;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.Serializable;

public class Dog extends ParentDog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 10L;
	String name;
	Integer age;
	transient String password;
	ExtraActivity activity;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Dog [name=" + name + ", age=" + age + ", password=" + password + ", numberOfLegs=" + getNumberOfLegs()+" ]";
	}

	public ExtraActivity getActivity() {
		return activity;
	}

	public void setActivity(ExtraActivity activity) {
		this.activity = activity;
	}
	
	
	//Interview Question
	//Suppose super class of a new class implement Serializable interface, how can you avoid new class to being serialized?

//	 private void writeObject(java.io.ObjectOutputStream stream)
//	            throws IOException {
//	        stream.writeObject(name);
//	        throw new NotSerializableException();
//	       
//	    }
//
//	    private void readObject(java.io.ObjectInputStream stream)
//	            throws IOException, ClassNotFoundException {
//	        name = (String) stream.readObject();
//	      
//	    }

}
