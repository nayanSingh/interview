package exception;

import java.io.FileNotFoundException;

public class Child extends Parent {

	@Override
	public void show()  throws RuntimeException{
		System.out.println("Child Show");
	}

	public static void main(String[] args) {
		Child c = new Child();
		c.show();
	}

}

//    Parent               Child                                                        Run
//    No Exception         Checked Exception                                            No
//    NO Exception         Unchecked Exception                                          Yes
//    Checked Exception    Same or Child checked or Unchecked Exception                 Yes
//    Unchecked Exception  Same , child unchecked exception  or no exception                 Yes
//    Unchecked Exception  No checked Exception
//    Unchecked Exception  RuntimeException Exception  
