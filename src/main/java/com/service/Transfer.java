package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletContext;


public class Transfer 
{
    public boolean existAccount(String accountno ,ServletContext app)
    {
    	try
    	{
    		PreparedStatement ps1=(PreparedStatement)app.getAttribute("selectUsersInfo");
        	ps1.setString(1, accountno);
        	ResultSet rst=ps1.executeQuery();
        	if(rst.next())
        	{
        		return true;
        	}
    	}
    	catch(Exception ex)
    	{
    		System.out.println(ex);
    	}
    	return false;
    }
    public boolean withdraw(ServletContext app, String fromAccountno ,String toAccountno, int amount)
    {
  	  boolean sufficient=false;
  	  try
  	  {
  		  PreparedStatement ps2=(PreparedStatement)app.getAttribute("selectAccounts");
  		  ps2.setString(1, fromAccountno);
  		  ResultSet rs=ps2.executeQuery();
  		  int balance=0;
  		  if(rs.next())
  		  {
  			  balance=Integer.parseInt(rs.getString("amount"));
  		  }
  		  if(amount<=balance)
  		  {
  			  //withdraw amount 
  			  DateTime datetime=new DateTime();
  	  		  String  date=datetime.date();
  	  		  String time=datetime.time();
  			  PreparedStatement ps3=(PreparedStatement)app.getAttribute("insertTransactionInfo");
  			  PreparedStatement ps1=(PreparedStatement)app.getAttribute("withdrawMoney");
  			  ps1.setInt(1, amount);
  			  ps1.setString(2,fromAccountno);
  			  ps1.executeUpdate();
  			  ps3.setInt(1,0);
  	          ps3.setString(2, fromAccountno);
  	          ps3.setString(3, date);
  	          ps3.setString(4, time);
  	          ps3.setInt(5, amount);
  	          ps3.setString(6, "Debit");
  	          ps3.setString(7,toAccountno);
  	          ps3.executeUpdate();
  	          //Deposit amount
  	          PreparedStatement ps4=(PreparedStatement)app.getAttribute("depositeMoney");
  	          ps4.setInt(1,amount);
  	          ps4.setString(2, toAccountno);
  	          ps4.executeUpdate();
  	          ps3.setInt(1,0);
	          ps3.setString(2, fromAccountno);
	          ps3.setString(3, date);
	          ps3.setString(4, time);
	          ps3.setInt(5, amount);
	          ps3.setString(6, "Credit");
	          ps3.setString(7,toAccountno);
	          ps3.executeUpdate();
  			  sufficient=true;
  			  return sufficient;
  		  }
  	  }
  	  catch(Exception ex)
  	  {
  		  System.out.println(ex);
  	  }
  	 return sufficient;
    }
}
