package companyProgram;
///Create Singltone class
public class Wunderman3 {
	
	
	 public class Test{
		 
		 private static Test test;
		 
		 
		 private Test(){
		 }
		 
		 
		 public static Test getInstance(){
		 
		 synchronize(Test.class){
		      if(this.test==null)
			    this.test=new Test();
			 }
			 
			  return this.test;
		 
		 }
		 
		 }

}
