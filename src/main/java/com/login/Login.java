package com.login;
import java.sql.*;

import javax.servlet.ServletContext;
import javax.servlet.http.*;

public class Login 
{
  public int   insertUser(ServletContext app, HttpServletRequest req)
  {
	 int accountno=0;
	 try
	 {
		PreparedStatement ps1=((PreparedStatement)app.getAttribute("insertUser"));
		PreparedStatement ps2=((PreparedStatement)app.getAttribute("selectAccountno"));
		String userid=req.getParameter("userid");
		ps1.setInt(1, 0);
		ps1.setString(2,userid ); 
		ps1.setString(3, req.getParameter("password")); 
		ps1.setString(4, req.getParameter("fullname")); 
		ps1.setString(5, req.getParameter("fathername")); 
		ps1.setString(6, req.getParameter("gender")); 
		ps1.setString(7, req.getParameter("dateofbirth")); 
		ps1.setString(8, req.getParameter("emailaddress"));
		ps1.setString(9, req.getParameter("mobilenumber")); 
		ps1.setString(10, req.getParameter("address")); 
		ps1.executeUpdate();
		ps2.setString(1, userid);
		ResultSet rst=ps2.executeQuery();
		if(rst.next())
		{
			accountno=rst.getInt(1);
		}
	    insertAccounts(userid,app);
			
	 }
	 catch(Exception ex)
	 {
		 System.out.println(ex);
	 }
	 return accountno;
  }

     private void insertAccounts(String userid,ServletContext app )throws Exception
     {
          PreparedStatement ps=(PreparedStatement)app.getAttribute("insertAccounts");
          ps.setInt(1,0);
          ps.setString(2, userid);
          ps.setInt(3, 0);
          ps.executeUpdate();
     }
    public ResultSet login(ServletContext app ,HttpServletRequest req)
    {
    	try
    	{
    		PreparedStatement ps=(PreparedStatement)app.getAttribute("selectUsers");
        	ps.setString(1,req.getParameter("userid"));
        	ps.setString(2, req.getParameter("password"));
        	ResultSet rs=ps.executeQuery();
        	return rs;     
        	
    	}
    	catch(Exception ex)
    	{
    		System.out.println(ex);
    	}
    	 return null;
    	 
    }
  
}
