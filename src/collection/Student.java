package collection;

class Student implements java.io.Serializable
{
  int roll,marks;
  String name,dob;
  Student() {
  }
  Student(int r,String nm,int mk,String db)
  {
  	roll = r;
  	name = nm;
  	marks = mk;
  	dob = db;
  }  
  void disp()
  {
     System.out.printf("%4d | %-10s | %04d | %s\n",roll,name,marks,dob);
  }    
}