package httpCall;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpUrlConnection {

	public static void main(String[] args) {
		getAPI();

	}

	private static void getAPI() {
		try {
			URL url = new URL("https://api.nasa.gov/planetary/apod?api_key=DEMO_KEY");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.addRequestProperty("accept", "application/json");
			InputStream i = connection.getInputStream();
			System.out.println(connection.getResponseCode());

			BufferedReader br = new BufferedReader(new InputStreamReader(i));
			StringBuffer output = new StringBuffer();
			String line = "";
			System.out.println("///////////////");
			while ((line = br.readLine()) != null) {
				output.append(line);
			}
			System.out.println(output);
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
