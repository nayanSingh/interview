package designPattern.decorator;

public class SwiftTop extends VehicleExtentions{
	
	
	private Vehicle vehicle;
	
	
	public SwiftTop(Vehicle vehicle){
		this.vehicle=vehicle;
	}

	@Override
	double cost() {
		return this.vehicle.cost()+400000;
	}

}
