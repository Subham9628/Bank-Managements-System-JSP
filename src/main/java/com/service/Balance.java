package com.service;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletContext;

public class Balance 
{
   public String getBalance(String accountno ,ServletContext app)
   {
	   try
	   {
		   PreparedStatement ps=(PreparedStatement)app.getAttribute("selectAccounts");
		   ps.setString(1, accountno);
		   ResultSet rs=ps.executeQuery();
		   if(rs.next())
		   {
			   return rs.getString("amount");
		   }
	   }
	   catch(Exception ex)
	   {
		   System.out.println(ex);
	   }
	
	   return null;
   }
}
