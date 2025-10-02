
package collection;// Vector with non Generic
import java.util.*;
class Vec
{
   public static void main(String aa[])
   {
     Vector a = new Vector(7,20);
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
     String s = a.get(2).toString(); // need to type casting 
     System.out.println("3rd element is - "+s);
     System.out.println("size is - "+a.size());
     System.out.println("capacity is - "+a.capacity());
     a.remove(2);
     a.remove("Amit");
     System.out.println(a);
     Collections.sort(a);
     System.out.println(a);
     // display with loop
     for(int i=0;i<a.size();i++)
       System.out.println(a.get(i));
     // display with for each loop
     for(Object o : a)
       System.out.println(o);
     
     System.out.println(a.clone()+"Clone");
     Iterator e = a.iterator();
 
     while(e.hasNext()){
       System.out.println(e.next());
       e.remove();
     }
     Object ar[] = a.toArray();
     for(Object o : ar)
       System.out.println(o);
     Enumeration r = a.elements();
     while(r.hasMoreElements())
        System.out.println(r.nextElement());	
   }
}