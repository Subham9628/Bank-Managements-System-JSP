package com.listener;

import java.sql.*;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
@WebListener
public class MyContextListener implements ServletContextListener
{
	Connection cn;
	ServletContext sc;
	Statement s;
	@Override
	public void contextInitialized(ServletContextEvent eve)
	{
	    sc=eve.getServletContext();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		    cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/","root","subham@123");
		    s=cn.createStatement();
		    s.execute("create database if not exists bank ");
		    cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank","root","subham@123");
		    tableCreate();
		    preparedStatementForUserLoginAndRegistation();
		    preparedStatementForServices();  
		} 
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}
	
	private void tableCreate()throws Exception
	 {
		    s=cn.createStatement();
		    String sql = "CREATE TABLE IF NOT EXISTS users ("
		            + "accountno BIGINT PRIMARY KEY AUTO_INCREMENT, "
		            + "userid VARCHAR(20) unique, "
		            + "password VARCHAR(20) NOT NULL, "
		            + "fullname VARCHAR(30) NOT NULL, "
		            + "fathername VARCHAR(30) NOT NULL, "
		            + "gender VARCHAR(10) NOT NULL, "
		            + "DOB VARCHAR(20) NOT NULL, "
		            + "emailaddress VARCHAR(30) UNIQUE, "
		            + "mobilenumber VARCHAR(20) NOT NULL, "
		            + "address VARCHAR(100) NOT NULL"
		            + ") AUTO_INCREMENT = 124534000;";
		    s.execute(sql);
		    String sql1="CREATE TABLE IF NOT EXISTS ACCOUNTS ("
		    		+ "    accountno BIGINT PRIMARY KEY AUTO_INCREMENT,"
		    		+ "    userid VARCHAR(20) unique,"
		    		+ "    amount int not null default 0"
		    		+ ")AUTO_INCREMENT=124534000;";
	        s.execute(sql1);
	        String sql2="Create table if not exists transactioninfo(tid int primary key AUTO_INCREMENT ,"
	        		+ "fromaccount bigint,date varchar(20),time varchar(20), amount int,type varchar(20),"
	        		+ " toaccount varchar(20) )auto_Increment=111111110;";
	        s.execute(sql2);
	 }
	 
	
	private void preparedStatementForUserLoginAndRegistation() throws Exception
	 {
		    PreparedStatement psinsertUser=cn.prepareStatement("insert into users values(?,?,?,?,?,?,?,?,?,?)");
		    sc.setAttribute("insertUser", psinsertUser);
		    PreparedStatement psSelectAccountno=cn.prepareStatement("select accountno from users where userid=?");
		    sc.setAttribute("selectAccountno", psSelectAccountno);
		    PreparedStatement psInsertAccounts=cn.prepareStatement("insert into accounts values (?,?,?)");
		    sc.setAttribute("insertAccounts", psInsertAccounts);
		    PreparedStatement psLoginUsers  =cn.prepareStatement("Select accountno , fullname  from users where userid=? and password=?");
		    sc.setAttribute("selectUsers", psLoginUsers);
		    PreparedStatement psSelectUsers  =cn.prepareStatement("Select *  from users where accountno=?");
		    sc.setAttribute("selectUsersInfo", psSelectUsers);
		    
	 }
	private void preparedStatementForServices()throws Exception
	{
		PreparedStatement psInsertTransaction=cn.prepareStatement("insert into transactioninfo values(?,?,?,?,?,?,?) ");
        sc.setAttribute("insertTransactionInfo", psInsertTransaction);
		PreparedStatement psSelectAccounts=cn.prepareStatement("select * from accounts where accountno=?");
        sc.setAttribute("selectAccounts", psSelectAccounts);
		PreparedStatement psDeposite=cn.prepareStatement("update accounts set amount =amount+? where accountno=?");
        sc.setAttribute("depositeMoney", psDeposite);  
        PreparedStatement psWithdraw=cn.prepareStatement("update accounts set amount=amount-? where accountno=?");
        sc.setAttribute("withdrawMoney", psWithdraw); 
        PreparedStatement psSelectTransactionInfo=cn.prepareStatement("select * from transactioninfo where fromaccount=?");
        sc.setAttribute("selectTransactionInfo", psSelectTransactionInfo);
        
		
	}
  
}
