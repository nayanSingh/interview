package designPattern.decorator;

public class Nexon extends VehicleExtentions{
	
	private Vehicle vehicle;
	
	
	public Nexon(Vehicle vehicle){
		this.vehicle=vehicle;
	}

	@Override
	double cost() {
		return this.vehicle.cost()+400000;
	}

}
