package work;

import java.io.IOException;

import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.Response;

public class TestOk {

	OkHttpClient client = new OkHttpClient();

	// code request code here
	String doGetRequest(String url) throws IOException {
		Request request = new Request.Builder().url(url).build();

		Response response = client.newCall(request).execute();
		return response.body().string();
	}

	// post request code here

	public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");



	public static void main(String[] args) throws IOException {

		// issue the Get request
		TestMain example = new TestMain();
		String getResponse = example.doGetRequest("https://www.vogella.com/");
		System.out.println(getResponse);

		// issue the post request

		// String json = example.bowlingJson("Jesse", "Jake");
		// String postResponse =
		// example.doPostRequest("http://www.roundsapp.com/post", json);
		// System.out.println(postResponse);
	}


}
