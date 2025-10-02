package httpCall;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientTest {

	public static void main(String[] args) {
		try {
			HttpClient client = HttpClient.newHttpClient();
			HttpRequest request = HttpRequest
					.newBuilder(URI.create("https://api.nasa.gov/planetary/apod?api_key=DEMO_KEY"))
					.header("accept", "application/json").build();
			HttpResponse<String> output=client.send(request, HttpResponse.BodyHandlers.ofString());
			System.out.println(output.body());
		} catch (Exception e) {
			
			e.printStackTrace();
		} 
	}

}
