package java8.defaultStaticMethod;

public class Car implements Vehicle ,Alarm{

    private String brand;
    
    // constructors/getters
    
    @Override
    public String getBrand() {
        return brand;
    }
    
    @Override
    public String speedUp() {
        return "The car is speeding up.";
    }
    
    @Override
    public String slowDown() {
        return "The car is slowing down.";
    }



	@Override
	public String turnAlarmOn() {
		Vehicle.getHorsePower(0, 0);// Utility Method in same place (Static in interface every implementation class will use )
		// TODO Auto-generated method stub
		return Alarm.super.turnAlarmOn();
		
	}

	@Override
	public String turnAlarmOff() {
		// TODO Auto-generated method stub
		return Alarm.super.turnAlarmOff();
	}
}
