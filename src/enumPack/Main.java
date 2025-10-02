package enumPack;

public class Main {
public static void main(String[] args) {
	
	for(Test1 t:Test1.values()){
		//t.setEnumValue(2);
		System.out.println(t.getEnumValue());
		System.out.println(t);
		System.out.println(t.ordinal());//return index of enum constant
	}
}
}
