package objectClass;

public class ChildClone extends TestClone{
	
	private String child;
	
	
	public ChildClone(String child) {
		this.child=child;
	}

	public String getChild() {
		return child;
	}

	public void setChild(String child) {
		this.child = child;
	}
	
	
	
	@Override
	public String toString() {
		return "ChildClone [child=" + child + "]";
	}

	public static void main(String[] args) {
		ChildClone cc=new ChildClone("Child");
		cc.setField2(10);
		System.out.println(cc);
		System.out.println(cc.getField1()+cc.getField2()+cc.getChild());
	}

}
