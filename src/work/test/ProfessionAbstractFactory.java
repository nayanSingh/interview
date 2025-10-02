package work.test;

import work.test.Main.Type;

public class ProfessionAbstractFactory extends AbstarctFactory {

	@Override
	protected Profession getPrfession(Type type) {
		if(Type.Teacher.equals(type)) {
		return new Teacher();
		}else if(Type.Engineer.equals(type)) {
			return new Engineer();
		}else {
			return null;
		}
	}

}
