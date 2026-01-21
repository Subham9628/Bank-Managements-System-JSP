package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletContext;

public class Withdraw 
{
  public boolean withdraw(ServletContext app, String accountno , int amount)
  {
	  boolean sufficient=false;
	  try
	  {
		  DateTime datetime=new DateTime();
		  String  date=datetime.date();
		  String time=datetime.time();
		  PreparedStatement ps3=(PreparedStatement)app.getAttribute("insertTransactionInfo");
		  PreparedStatement ps2=(PreparedStatement)app.getAttribute("selectAccounts");
		  PreparedStatement ps1=(PreparedStatement)app.getAttribute("withdrawMoney");
		  
		  ps2.setString(1, accountno);
		  ResultSet rs=ps2.executeQuery();
		  int balance=0;
		  if(rs.next())
		  {
			  balance=Integer.parseInt(rs.getString("amount"));
		  }
		  if(amount<=balance)
		  {
			  ps1.setInt(1, amount);
			  ps1.setString(2,accountno);
			  ps1.executeUpdate();
			  ps2.setInt(1,0);
	          ps3.setString(2, accountno);
	          ps3.setString(3, date);
	          ps3.setString(4, time);
	          ps3.setInt(5, amount);
	          ps3.setString(6, "Debit");
	          ps3.setString(7,"self");
	          ps3.executeUpdate();
			  sufficient=true;
			  return true;
		  }
	  }
	  catch(Exception ex)
	  {
		  System.out.println(ex);
	  }
	 return sufficient;
  }
}
