package designPattern.decorator;

public class Swift extends VehicleExtentions{
	
	
	private Vehicle vehicle;
	
	
	public Swift(Vehicle vehicle){
		this.vehicle=vehicle;
	}

	@Override
	double cost() {
		return this.vehicle.cost()+400000;
	}

}
