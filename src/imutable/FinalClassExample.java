package imutable;

import java.util.HashMap;
import java.util.Iterator;

public final class FinalClassExample {

	private final int id;

	private final String name;

	private final HashMap<String, String> metaData;

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	/**
	 * Accessor function for mutable objects
	 */
	public HashMap<String, String> getTestMap() {
		// return testMap;
		return (HashMap<String, String>) metaData.clone();
	}

	/**
	 * Constructor performing Deep
	 * 
	 * @param id
	 * @param name
	 * @param metaData
	 */

	public FinalClassExample(int id, String name, HashMap<String, String> metaData) {
		System.out.println("Performing Deep  for Object initialization");
		this.id = id;
		this.name = name;
		HashMap<String, String> newMetaData = new HashMap<String, String>();
		String key;
		Iterator<String> it = metaData.keySet().iterator();
		while (it.hasNext()) {
			key = it.next();
			newMetaData.put(key, metaData.get(key));
		}
		this.metaData = newMetaData;
		//this.metaData=(HashMap<String, String>) metaData.clone();// Still will work becouse colone alredy done in cosructor and String is immutable
	}

	/**
	 * Constructor performing Shallow
	 * 
	 * @param i
	 * @param n
	 * @param hm
	 */
	/**
	 * public FinalClassExample(int i, String n, HashMap<String,String> hm){
	 * System.out.println("Performing Shallow for Object initialization");
	 * this.id=i; this.name=n; this.testMap=hm; }
	 */

	/**
	 * To test the consequences of Shallow and how to avoid it with Deep for
	 * creating immutable classes
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		HashMap<String, String> metaData = new HashMap<String, String>();
		metaData.put("1", "first");
		metaData.put("2", "second");

		String name = "original";

		int id = 10;

		FinalClassExample ce = new FinalClassExample(id, name, metaData);

		// Lets see whether its copy by field or reference
		System.out.println(name == ce.getName());
		System.out.println(metaData == ce.getTestMap());
		// print the ce values
		System.out.println("ce name:" + ce.getName());
		System.out.println("ce testMap:" + ce.getTestMap());
		System.out.println("ce testMap hashcode:" + ce.getTestMap().hashCode());
		System.out.println("ce testMap" + ce.getTestMap());
		// change the local variable values
		name = "modified";
		metaData.put("3", "third");
		// print the values again
		System.out.println("ce name after local variable change:" + ce.getName());
		System.out.println("ce testMap after local variable change:" + ce.getTestMap());
		System.out.println("ce testMap hashcode:" + ce.getTestMap().hashCode());
		System.out.println("ce testMap object:" + ce.getTestMap());

		System.out.println("ce testMap after changing variable from accessor methods:" + ce.getTestMap());
		

	}

}
