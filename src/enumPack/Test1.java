package enumPack;

import java.util.Arrays;

public enum Test1 {
	A(1), B(2), C(3);

	private int enumValue;

	Test1(int v) {
		this.enumValue = v;
	}

	public int getEnumValue() {
		return enumValue;
	}

	public void setEnumValue(int enumValue) {
		this.enumValue = enumValue;
	}
	
	public static void main(String[] args) {
		System.out.println(Arrays.asList(Test1.values()));
		System.out.println(Test1.values());
		
	}

}
