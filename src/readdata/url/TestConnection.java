package readdata.url;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;


public class TestConnection {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		URL url=new URL("https://jsonplaceholder.typicode.com/todos/1");
		HttpURLConnection conn = (HttpURLConnection) url.openConnection();
		conn.setRequestMethod("GET");
		System.out.println(conn.getResponseCode());
		InputStream inputStream = conn.getInputStream();
		BufferedReader br=new BufferedReader(new InputStreamReader(inputStream));
		String line;
		while((line=br.readLine())!=null) {
			System.out.println(line);
		}
		conn.disconnect();
	}

}
