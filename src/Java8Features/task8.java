package Java8Features;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

//import jdk.jfr.internal.periodic.PeriodicEvents;

public class task8 {
      public static void main(String[] args) {
		LocalDate d1= LocalDate.now();
		
		LocalDateTime d2= LocalDateTime.now();
		
		LocalTime d3 = LocalTime.now();
		ZonedDateTime d4= ZonedDateTime.now();
		
		System.out.println("LocalDate  :"+d1);
		System.out.println("LocalDateTime  :"+d2);
		System.out.println("LocalTime  :"+d3);
		System.out.println("ZonedDateTime  :"+d4);
		
		LocalDate d5= LocalDate.of(2004,05,22);
		
		Period p= Period.between(d5, d1);
		
		System.out.println("my years calculated :"+p.getYears());
		System.out.println("my months calculated :"+p.getMonths());
		System.out.println("my days calculated :"+p.getDays());
//		System.out.println("my year calculated :"+p.ge);
		
		
//		Date time formate
		
		DateTimeFormatter d= DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		System.out.println(d5.format(d));
		
		System.out.println("my years calculated :"+p.getYears());
		
		
		
		
		
		
	}
}
