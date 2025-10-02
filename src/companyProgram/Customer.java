package companyProgram;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Customer {

	private Integer id;
	private String city;
	public Integer amount;

	Customer(int id, String city, int amount) {
		this.id = id;
		this.city = city;
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", city=" + city + ", amount=" + amount + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(city, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return Objects.equals(city, other.city) && Objects.equals(id, other.id);
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public static void main(String[] args) {

		Map<Customer, Integer> map = new LinkedHashMap<Customer, Integer>();

		Customer customer2 = new Customer(2, "Mumbai", 10);
		Customer customer3 = new Customer(3, "Delhi", 50);
		Customer customer5 = new Customer(2, "Mumbai", 400);
		Customer customer1 = new Customer(1, "Noida", 100);
		Customer customer4 = new Customer(1, "Noida", 300);
		List<Customer> cusomerList = new ArrayList<Customer>();
		cusomerList.add(customer1);
		cusomerList.add(customer2);
		cusomerList.add(customer3);
		cusomerList.add(customer4);
		cusomerList.add(customer5);
		for (Customer customer : cusomerList) {
			buy(map, customer);
		}

		System.out.println();
		Customer c = map.entrySet().stream().map(e -> {
			e.getKey().setAmount(e.getValue());
			return e.getKey();
		}).max((c1, c2) -> (c1.getAmount() > c2.getAmount()) ? 1 : (c1.getAmount() < c2.getAmount()) ? -1 : 0).get();
		System.out.println(map);
		System.out.println(c);

	}

	private static void buy(Map<Customer, Integer> map, Customer customer) {

		Integer amount = map.get(customer);
		if (amount == null) {
			map.put(customer, customer.getAmount());
		} else {
			amount = amount + customer.getAmount();
			customer.setAmount(amount);
			map.put(customer, amount);
		}
		System.out.println(customer);
	}

}
