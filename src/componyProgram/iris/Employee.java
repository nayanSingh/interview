package componyProgram.iris;

import java.util.Objects;

public class Employee {
	
	private final int id;
	private final String name;
	private final Address add;
	
	Employee(int id,String name,Address add) {
		this.id=id;
		this.name=name;
		this.add=add;
	}
	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	

	public Address getAdd() throws CloneNotSupportedException {
		return (Address) add.clone();
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}
	
	public static void main(String[] args) throws CloneNotSupportedException {
		Address add=new Address();
		add.setCity("Chunar");
		//Address add2=(Address) add.clone();	
		Employee e=new Employee(0,"Nayan",add);
		System.out.println(e.getAdd().getCity());
		
	}
	
	
	

}
