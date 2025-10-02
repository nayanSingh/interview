package work.test;

import work.test.Main.Type;

public class TraineeProfessionAbstractFactory extends AbstarctFactory {

	@Override
	protected Profession getPrfession(Type type) {
		if(Type.Teacher.equals(type)) {
		return new TraineeTeacher();
		}else if(Type.Engineer.equals(type)) {
			return new TraineeEngineer();
		}else {
			return null;
		}
	}


}
