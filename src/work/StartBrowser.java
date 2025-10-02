package work;

import java.awt.Desktop;
import java.net.URI;

public class StartBrowser {

  public static void main(String args[])
 
  {
	  try {
		  Desktop desktop = java.awt.Desktop.getDesktop();
		  URI oURL = new URI("http://www.google.com");
		  desktop.browse(oURL);
		} catch (Exception e) {
		  e.printStackTrace();
		}
  }
}
