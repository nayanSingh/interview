package designPattern.abstractFactory;

public class TraineeProfessionAbstractFactory extends AbstractFactory{

	@Override
	public Profession getProfession(String professionType) {
			
			if(professionType==null)
				return null;
			else if(professionType=="Teacher")
				return new TraineeTeacher();
			else if(professionType=="Engineer")
				return new TraineeEngineer();
			else
				return null;
	}
	
	

}
