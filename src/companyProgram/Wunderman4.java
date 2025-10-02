package companyProgram;
/// Sort using Comparable interface
public class Wunderman4 {
	class Emp  implements Comprable<Emp>{


		private String name;

		private int age;


		public int compareTo(Emp emp){
		  
		  
		  if(this.age>emp.getAge())
		  retrun 1;
		  else if(this.age<emp.getAge())
		  retrun -1
		  else
		  return 0

		}




		}
}
