package readdata.url;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class ReadFromWeb {

	public static void main(String[] args) {
		try {
		var url = new URL("https://jsonplaceholder.typicode.com/todos/1");
		try (var br = new BufferedReader(new InputStreamReader(url.openStream()))) {

			String line;

			var sb = new StringBuilder();

			while ((line = br.readLine()) != null) {

				sb.append(line);
				sb.append(System.lineSeparator());
			}

			System.out.println(sb);
		}
		}catch (Exception e) {
			// TODO: handle exception
		}
	}

}
