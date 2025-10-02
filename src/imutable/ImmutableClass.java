package imutable;

public final class ImmutableClass {

	private final String name;

	private final Address address;

	public ImmutableClass(String name,Address address) {
		this.name = name;
		this.address = new Address(address.getCity());
	}

	public String getName() {
		return name;
	}

	public Address getAddress() {
	    Address s=new Address();
	    s.setCity(address.getCity());
	    return s;
	}

	@Override
	public String toString() {
		return "ImmutableClass [name=" + name + ", address=" + address + "]";
	}
	
	
	

}
