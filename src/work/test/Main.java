package work.test;


public class Main {
	public enum Type{Teacher, Engineer};
	public static void main(String[] args) {
		
		AbstarctFactory factory=AbstractFactoryProducer.getFactory(true);
		Profession profession=factory.getPrfession(Type.Teacher);
		profession.print();
	}

}
