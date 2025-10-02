package programs;

public class GardianCompany {

	public static void main(String[] args) {
		String s = "aaabbaccdddx";
		// output =a3b2a1c2d3
		String[] array = s.split("");
		// System.out.println(array[0]);
		String output = "";
		for (int i = 0; i < array.length; i++) {
			int count = 1;
			boolean lastElement = false;
			for (int j = i + 1; j < array.length; j++) {
				lastElement = true;
				if (array[i].equals(array[j]))
					count++;
				else {
					output = output + array[i] + count;
					i = j - 1;
					lastElement = false;
					break;
				}
			}
			if (lastElement) {
				output = output + array[i] + count;
				break;
			}
		}
		System.out.println(output);

	}
}
