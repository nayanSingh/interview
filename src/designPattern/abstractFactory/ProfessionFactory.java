package designPattern.abstractFactory;

public class ProfessionFactory {

	public static Profession getProfession(String professionType) {
		if (professionType == "Teacher")
			return new Teacher();
		else if (professionType == "Engineer")
			return new Engineer();
		else
			return null;
	}

}
