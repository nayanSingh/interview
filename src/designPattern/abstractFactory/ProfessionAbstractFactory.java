package designPattern.abstractFactory;

public class ProfessionAbstractFactory extends AbstractFactory{

	@Override
	public Profession getProfession(String professionType) {
			
			if(professionType==null)
				return null;
			else if(professionType=="Teacher")
				return new Teacher();
			else if(professionType=="Engineer")
				return new Engineer();
			else
				return null;
	}
	
	

}
