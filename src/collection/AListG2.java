package collection;

// ArrayLists with Generic
import java.util.*;
class AListG2
{
   public static void main(String aa[])
   {
     List<Student> a = new ArrayList<Student>();
     a.add(new Student(1001,"Karan",871,"20-Jan-1978"));
     a.add(new Student(1002,"Aayush",971,"20-Jan-1973"));
     a.add(new Student(1003,"Manish",891,"20-Jan-1988"));
     a.add(new Student(1004,"Piyush",861,"20-Mar-1979"));
     System.out.println(a);
     Student s = a.get(2);
     s.disp();
     a.remove(2);
     s = a.get(2);
     s.disp();
     System.out.println(a);
     // display with for each loop
     for(Student o : a)
       o.disp();
     a.clear();
     System.out.println(a);
     if(a.isEmpty())
       System.out.println("ur set is Empty");

   }
}