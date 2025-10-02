package companyProgram;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
// What will be the size of set if add two Employee with same id and name 
//without override the hashcode and equals methods
class Employee{
	private int id;
	private String name;
	
	public Employee(int id,String ename) {
		this.id=id;
		this.name=ename;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
//	@Override
//	public int hashCode() {
//		return Objects.hash(id, name);
//	}
//	@Override
//	public boolean equals(Object obj) {
//		if (this == obj)
//			return true;
//		if (obj == null)
//			return false;
//		if (getClass() != obj.getClass())
//			return false;
//		Employee other = (Employee) obj;
//		return id == other.id && Objects.equals(name, other.name);
//	}
	
	
	
	
}
public class PayCraft {
	
	public static void main(String[] args) {
		
		Set<Employee> set=new HashSet<Employee>();
		set.add(new Employee(1, "Nayan"));
		set.add(new Employee(1, "Nayan"));
		System.out.println(set.size());
		
	}

}
