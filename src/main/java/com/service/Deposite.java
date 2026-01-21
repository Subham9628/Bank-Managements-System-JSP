package com.service;

import java.sql.PreparedStatement;

import javax.servlet.ServletContext;


public class Deposite 
{
    public void deposite(ServletContext app, String accountno ,int  amount)
    {
    	try
    	{	
    		DateTime datetime=new DateTime();
    		String date=datetime.date();
    		String time=datetime.time();
        	PreparedStatement ps=(PreparedStatement)app.getAttribute("depositeMoney");
        	PreparedStatement ps2=(PreparedStatement)app.getAttribute("insertTransactionInfo");
        	ps.setInt(1,amount);
        	ps.setString(2, accountno);
        	ps.executeUpdate();
        	ps2.setInt(1,0);
        	ps2.setString(2, accountno);
        	ps2.setString(3, date);
        	ps2.setString(4, time);
        	ps2.setInt(5, amount);
        	ps2.setString(6, "Credit");
        	ps2.setString(7,"self");
        	ps2.executeUpdate();
       	}
    	catch(Exception ex)
    	{
    		System.out.println(ex);
    	}
    	
    	
    }
}
