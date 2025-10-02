package designPattern.abstractFactory;

public class Main {
	
	public static void main(String[] args) {
		
//		Profession profession=ProfessionFactory.getProfession("Teacher");
//		profession.print();
		
		
		AbstractFactory factory = AbstractFactoryProducer.getFactory(true);
		Profession profession = factory.getProfession("Teacher");
		profession.print();
		
	}

}
