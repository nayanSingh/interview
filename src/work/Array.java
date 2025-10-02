package work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Array {
	
	public static void main(String[] args) {
		
		List<String> list=Collections.synchronizedList(new ArrayList<String>());
		list.add("A");
		list.add("B");
		list.add("C");
		list.add("D");
		list.add("E");
		System.out.println(list);
		List<String > rList=new ArrayList<String>();

		for(String l:list){
			if(l=="C"||l=="A")
				rList.add(l);
				//list.remove(l);
		}
		for(String r:rList){
			list.remove(r);
		}
		System.out.println(list);
	}

}
