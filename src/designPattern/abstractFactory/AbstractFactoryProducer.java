package designPattern.abstractFactory;

public class AbstractFactoryProducer {
	
	
	public static AbstractFactory getFactory(boolean isTrainee) {
		if(isTrainee)
			return new TraineeProfessionAbstractFactory();
		else
			return new ProfessionAbstractFactory();
	}

}
