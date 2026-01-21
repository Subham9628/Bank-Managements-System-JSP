<%@ page import="java.sql.*" %>
<html>
<style>
 td{
  text-align: left;
  font-size: 25px;
  padding:10px 10px 10px 20px;
  color:green;
 }
 th
 {
    
    background-color: green;
    font-size:30px;
    padding:10px 10px 10px 0px;
   
 }
 .container
 {
    margin:50px 0px 100px 150px;
    height:auto;
    width:1200px;
    border:5px solid lightgreen;
    background-color: white;
  
 }
 table
 {
   width:1200px;
   
 }
 .text-success
 {
    color:green;
 }
  .text-danger
 {
    color:red;
 }
</style>
<%@include file="navbar.jsp" %>

<body class="bg-light text-center">
      <div class="container">
       <table cellspacing="0" >
       <thead>
        <tr>
         <th>S.No</th><th>From Account</th><th>To Account</th>
         <th>Amount</th><th>Date</th><th>Time</th><th>Type</th>
        </tr>
       </thead>
       <tbody>
       <%
       int sn=0;
       PreparedStatement ps=(PreparedStatement)application.getAttribute("selectTransactionInfo");
       ps.setString(1,(String)session.getAttribute("accountno"));
       ResultSet rst=ps.executeQuery(); 
       while(rst.next())
       {
    	 String fa=rst.getString("fromaccount");
    	 String ta=rst.getString("toaccount");
    	 String type=rst.getString("type");
         %>
         <tr>
          <td><%=++sn%></td>
          <td><%=fa%></td>
          <td><%=ta%></td>
          <td class='<%=type.equals("Credit")?"text-success":"text-danger"%>'> <%=rst.getInt("amount")%></td>
          <td><%=rst.getString("date")%></td>
          <td><%=rst.getString("time")%></td>
          <td class='<%=type.equals("Credit")?"text-success":"text-danger"%>'><%=type%></td>	
         </tr>
        <%}%>
       </tbody>
      </table>	
  </div> 
  <%@include file="footer2.jsp" %>
  <%@include file="footer1.jsp" %>
  </body>
  </html>
