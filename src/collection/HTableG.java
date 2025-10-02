package collection;

// Hashtable with Generic
import java.util.*;
class HTableG
{
   public static void main(String aa[])
   {
     Hashtable<String,String> a = new Hashtable<String,String>();
     a.put("a9","Manish");
     a.put("a1","Karan");
     a.put("a6","Piyush");
     a.put("a3","Pankaj");
     a.put("a4","Amit");
     a.put("a8","Akash");
     a.put("a2","Anand");
     a.put("a1","Ankur");
     //a.put(null, "Not Allowed");
   //  a.put("Null Value Not Allowed", null);
     System.out.println(a);
     String s = a.get("a1");
     System.out.println("a1 is - "+s);
     Set<String> k = a.keySet();
     for(String o : k)
       System.out.println(a.get(o));
     a.clear();
     if(a.isEmpty())
       System.out.println("ur set is Empty");	
   }
}