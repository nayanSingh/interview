// Create immutable class
package companyProgram;
///

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ITC1 {
	
		 
		 private final String name;
		 
		 private int  age;
		 
		 private final Map<String,Integer> map;
		 
		 
		 ITC1(String name,int age,Map<String, Integer> map){
		 this.name=name;
		 this.age=age;
		 Map<String, Integer> m=new HashMap<String,Integer>();

		for(Entry<String, Integer> e: map.entrySet()){

		m.put(e.getKey(),e.getValue());

		}
		this.map=m;
		 
		 }
		 
		 
		public String getName(){
		 return this.name;
		}


		public Map getMap(){
		Map m=new HashMap<String,Integer>();

		for(Entry e: map.entrySet()){

		m.put(e.getKey(),m.getValue());
		}
		return m;
		}
		 
		 
		 }}
