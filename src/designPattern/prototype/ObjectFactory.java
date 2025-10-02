package designPattern.prototype;

import java.util.HashMap;
import java.util.Map;

public class ObjectFactory {

	private static Map<Integer, Base> map = new HashMap<Integer, Base>();

	public static Base getInstance(int  id) throws CloneNotSupportedException {
		Base base = map.get(id);
		return (Base) base.cloneMethod();
	}
	
	public static void loadObjects() {
		MetalContainer mContainer=new MetalContainer();
		mContainer.setId(1);
		map.put(mContainer.getId(), mContainer);
		PlasticContainer pContainer=new PlasticContainer();
		pContainer.setId(2);
		map.put(pContainer.getId(), pContainer);
		
		
	}

}
