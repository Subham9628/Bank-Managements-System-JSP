package com.service;

import java.time.LocalDate;
import java.time.LocalTime;

public class DateTime
{
   public String  date()
   {
	   LocalDate date=LocalDate.now();
	   StringBuilder builder=new StringBuilder();
	   builder.append(date.getDayOfMonth()+"-");
	   builder.append(date.getMonthValue()+"-");
	   builder.append(date.getYear());
	   return builder.toString();
   }
   public String  time()
   {
	   LocalTime time=LocalTime.now();
	   StringBuilder builder=new StringBuilder();
	   builder.append(time.getHour()+":");
	   builder.append(time.getMinute());
	   return builder.toString();
   }
   
   
}
