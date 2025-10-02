package collection;

// HashSet with non Generic
import java.util.*;
class HSetG
{
   public static void main(String aa[])
   {
     Set<String> a = new HashSet<String>();
     a.add("Karan");
     a.add("Manish");
     a.add("Karan");
     a.add("Piyush");
     a.add("Karan");
     a.add("Pankaj");
     a.add("Karan");
     a.add("Amit");
     a.add("Akash");
     a.add("Anand");
     a.add("Karan");
     a.add("Ankur");
     a.add(null);
     a.add(null);
     System.out.println(a);
     a.remove(2);
     a.remove("Amit");
     System.out.println(a);
     // display with for each loop
     
     Iterator e = a.iterator();
     while(e.hasNext())
       System.out.println(e.next());
     a.clear();
     if(a.isEmpty())
       System.out.println("ur set is Empty"); 
   }
}