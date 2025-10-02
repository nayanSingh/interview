package designPattern.prototype;

public class PlasticContainer extends Base {
	
	private int id;

	@Override
	public int getWidth() {
		return 20;
	}

	@Override
	public int getHeight() {
		return 10;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

}
