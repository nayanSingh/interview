package java8.datetime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.concurrent.TimeUnit;

public class Test {
	public static void main(String[] args) throws InterruptedException {

		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalTime time = LocalTime.now();
		System.out.println(time);

		LocalDate date2 = LocalDate.parse("2014-05-12");
		System.out.println(date2);

		LocalDateTime dateTime1 = LocalDateTime.now();
		System.out.println(dateTime1);
		TimeUnit.SECONDS.sleep(1);
		LocalDateTime dateTime2 = LocalDateTime.now();
		System.out.println(dateTime2);
		
		if(dateTime1.isBefore(dateTime2)) {
			System.out.println("Data Time 1 is bigger");
		}else if(dateTime1.equals(dateTime2)) {
			System.out.println("Data Time 1 is equal");
		}else {
			System.out.println("Data Time 1 is smaller");
		}
		
		

	}

}
