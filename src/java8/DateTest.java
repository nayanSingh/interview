package java8;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class DateTest {
	
	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		System.out.println("The current date is: "+date);
		
		LocalTime time=LocalTime.now();
		System.out.println("the current date is:"+time);
		
		LocalDateTime dateTime=LocalDateTime.now();
		System.out.println("Current date and time: "+dateTime);
		
		DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String formatDateTime=dateTime.format(format);
		System.out.println("Formated Date and time is:"+formatDateTime);
		
	    // printing months days and seconds
	    Month month = dateTime.getMonth();
	    int day = dateTime.getDayOfMonth();
	    int seconds = dateTime.getSecond();
	    System.out.println("Month : "+month+" day : "+
	                        day+" seconds : "+seconds);
	    
	 // printing some specified date
	    LocalDate date2 = LocalDate.of(1950,1,26);
	    System.out.println("the republic day :"+date2);
	  
	    // printing date with current time.
	    LocalDateTime specificDate =
	    		dateTime.withDayOfMonth(24).withYear(2016);
	 
	    System.out.println("specific date with "+
	                       "current time : "+specificDate);
	}

}
