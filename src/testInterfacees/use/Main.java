package testInterfacees.use;

public class Main {
	
 public static void main(String[] args) {
	 
	 Teacher teacher=new Teacher("Teacher");
	 Student stutent=new Student("Student");
	 Parents parent=new Parents("Parent");
	 
	 BaseController base=new BaseController(stutent);
	 base.getName();
	
}

}
