package collection;

// HashMap with Generic
import java.util.*;
class TMapG2
{
   public static void main(String aa[])
   {
     Map<Integer,Student> a = new TreeMap<Integer,Student>();
     a.put(1004,new Student(1004,"Piyush",861,"20-Mar-1979"));
     a.put(1001,new Student(1001,"Karan",871,"20-Jan-1978"));
     a.put(1003,new Student(1003,"Manish",891,"20-Jan-1988"));
     a.put(1002,new Student(1002,"Aayush",971,"20-Jan-1973"));
     System.out.println(a);
     Student s = a.get(1001);
     s.disp();
     Set<Integer> k = a.keySet();
     for(int o : k)
     {
     	s = a.get(o);
     	s.disp();
     }	
     a.clear();
     if(a.isEmpty())
       System.out.println("ur set is Empty");	
   }
}