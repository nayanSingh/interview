package componyProgram.iris;

public class Address  implements Cloneable {
    private String city;
    private String pin;
    
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPin() {
		return pin;
	}
	public void setPin(String pin) {
		this.pin = pin;
	}
	

	
	
	protected Object clone() throws CloneNotSupportedException{
	      return super.clone();
	   }
	
    
}
