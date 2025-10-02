package exception.checked;

import java.io.IOException;

public class Parent {

	private String name;

	public Parent(String name) throws IOException {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
