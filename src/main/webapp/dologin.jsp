<jsp:useBean id="login" class="com.login.Login" />
<%@page import="java.sql.ResultSet" %>


<%
    ResultSet rs=login.login(application, request );
    if(rs!=null &&rs.next())
    {
    	String accountno=rs.getString(1);
    	String fullname=rs.getString(2);
    	session.setAttribute("accountno", accountno);
    	session.setAttribute("fullname", fullname);
    	//rs.close();//close the result set object
    	response.sendRedirect("home.jsp");
    	
    }
    else
    {
    	session.setAttribute("error", "userid or password is Incorrect");
    	response.sendRedirect("login.jsp");
    }
  %>


