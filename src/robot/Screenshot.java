package robot;
import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
public class Screenshot {
	
public static void main(String arg[])
		{
			try{
				Robot robot=new Robot();
				BufferedImage bi=robot.createScreenCapture(new Rectangle(500,300));
				ImageIO.write(bi, "jpg", new File("E:/imageTest.jpg"));
				
			}
			catch(AWTException e){
				e.printStackTrace();
			}catch(IOException e){
				e.printStackTrace();
			}
		}

	}


