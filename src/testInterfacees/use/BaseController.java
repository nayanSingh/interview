package testInterfacees.use;

public class BaseController  {

	private Detail detail;

	public BaseController(Detail detail) {
	this.detail=detail;
	}
	
	public void getName(){
		detail.getAllName();
	}

}
