package serialization;

public class ParentDog {
	
	private int numberOfLegs=4;

	public int getNumberOfLegs() {
		return numberOfLegs;
	}

	public void setNumberOfLegs(int numberOfLegs) {
		this.numberOfLegs = numberOfLegs;
	}

	@Override
	public String toString() {
		return "ParentDog [numberOfLegs=" + numberOfLegs + "]";
	}
	

	
	

}
