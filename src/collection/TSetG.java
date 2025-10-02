// TreeSet with Generic
package collection;
import java.util.*;
class TSetG
{
   public static void main(String aa[])
   {
     Set<String> a = new TreeSet<String>();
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
     System.out.println(a);
     a.remove("Amit");
     System.out.println(a);
     // display with for each loop
     for(String o : a)
       System.out.println(o);
     Iterator e = a.iterator();
     while(e.hasNext())
       System.out.println(e.next());
     a.clear();
     if(a.isEmpty())
       System.out.println("ur set is Empty"); 
   }
}