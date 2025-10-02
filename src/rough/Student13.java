package rough;

public class Student13 {

	    int id;
	    String name;
	    Student13(int a){System.out.println("default constructor is invoked");}
	    
	    Student13(int id,String name){
	    this (2);//it is used to invoked current class constructor.
	    this.id = id;
	    this.name = name;
	    }
	    void display(){System.out.println(id+" "+name);}
	    
	    public static void main(String args[]){
	    Student13 e1 = new Student13(111,"karan");
	    Student13 e2 = new Student13(222,"Aryan");
	    e1.display();
	    e2.display();
	   }
	}



