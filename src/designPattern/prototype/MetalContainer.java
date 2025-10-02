package designPattern.prototype;

public class MetalContainer extends Base{
	
	private int id;
	

	@Override
	public int getWidth() {
		// TODO Auto-generated method stub
		return 10;
	}

	@Override
	public int getHeight() {
		// TODO Auto-generated method stub
		return 10;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	


}
