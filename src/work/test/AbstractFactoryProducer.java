package work.test;

public class AbstractFactoryProducer {

	public static AbstarctFactory getFactory(boolean isTrainee) {
		if (isTrainee)
			return new ProfessionAbstractFactory();
		else
			return new TraineeProfessionAbstractFactory();
	}

}
