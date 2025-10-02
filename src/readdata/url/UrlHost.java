package readdata.url;

import java.net.MalformedURLException;
import java.net.URL;

public class UrlHost {
	public static void main(String aa[]) throws MalformedURLException
	{
		URL u=new URL("https://sonbhadra.info");
		System.out.println(u.getHost());
		System.out.println(u.getPort());
		System.out.println(u.getProtocol());

		
		
	}

}
