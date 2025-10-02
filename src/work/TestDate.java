package work;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class TestDate {
	
	public static void main(String[] args) {
		 LocalDateTime currentTime = LocalDateTime.now(ZoneId.of("UTC"));
		    Instant instant = currentTime.toInstant(ZoneOffset.UTC);
		    Date currentDate = Date.from(instant);
		    System.out.println("Current Date = " + currentDate);
		    currentTime.plusHours(12);
		    Instant instant2 = currentTime.toInstant(ZoneOffset.UTC);
		    Date expiryDate = Date.from(instant2);
		    System.out.println("After 12 Hours = " + expiryDate);
		    
		    Date oldDate = new Date(); // oldDate == current time
		    System.out.println(oldDate);
		    Date expiryDate = new Date(new Date().getTime() + TimeUnit.HOURS.toMillis(2));
		    System.out.println(newDate);
	}

	
	
	
	
	
	
	
}
