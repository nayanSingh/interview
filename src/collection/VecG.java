// Vector with Generic
package collection;
import java.util.*;
class VecG
{
   public static void main(String aa[])
   {
     Vector<String> a = new Vector<String>();
     a.add("Manish");
     a.add("Karan");
     a.add("Piyush");
     a.add("Pankaj");
     a.add("Amit");
     a.add("Akash");
     a.add("Anand");
     a.add("Ankur");
     a.add(2,"Aayush");
     System.out.println(a);
     String s = a.get(2);
     System.out.println("3rd element is - "+s);
     a.remove(2);
     a.remove("Amit");
     System.out.println(a);
     Collections.sort(a);
     System.out.println(a);
     // display with loop
     for(int i=0;i<a.size();i++)
       System.out.println(a.get(i));
     // display with for each loop
     for(String o : a)
       System.out.println(o);
     Iterator<String> e = a.iterator();
     while(e.hasNext())
       System.out.println(e.next());
     Enumeration<String> enu=a.elements();
     while(enu.hasMoreElements()){
    	 System.out.print(enu.nextElement()+",");
     }
     a.clear();
     System.out.println(a);
     if(a.isEmpty())
       System.out.println("ur set is Empty");

   }
}