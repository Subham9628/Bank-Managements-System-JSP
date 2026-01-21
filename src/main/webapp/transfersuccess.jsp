<jsp:useBean  id="datetime" class="com.service.DateTime" scope="application"/>
<jsp:useBean  id="transfer" class="com.service.Transfer" scope="application"/>
<jsp:useBean  id="withdraw" class="com.service.Withdraw" scope="application"/>
<html>
<style>
.container
{ 
  border:10px solid lightgreen;
  border-radius:20px;
  height:300px;
  width:500px;
  margin:30px 500px 50px 500px;
  background-color: white;
}
.head
{   
    margin:0px;
    text-align:center;
    padding:5px ;
    background-color: green;
    font-size:30px;
}
td ,th{
  padding:5px 20px 5px 0px;
  font-size:20px;
  text-align: left;
 }
 td
 {
   color:green;
 }
 .table
 {
   width:500px;  
 }
 .home
 {
   background-color: gray;
   padding:5px 10px;
   border-radius:20px;
   color:black;
    text-decoration:none;
    margin-left:20px;
 }
 .download
 {
   background-color:blue;
   padding:5px 10px;
   border-radius: 20px;
   color:black;
   text-decoration:none;
 }
 .download:hover
 {
   background-color:navy;
 }
 .text-danger
  {
    color:red;	
  }
</style>

<body>
<%
   
   String toAccountNo=(String)request.getParameter("accountno");
   boolean exist=transfer.existAccount(toAccountNo,application);
   if(!exist)
   {
	  request.setAttribute("error", "Account number does not exist");
	  RequestDispatcher rd = request.getRequestDispatcher("fundtransfer.jsp");
	  rd.forward(request, response);
   }
   String fromAccountNo=(String)session.getAttribute("accountno");
   int amount=Integer.parseInt(request.getParameter("money"));
   boolean success=transfer.withdraw(application, fromAccountNo, toAccountNo, amount);
   if(!success)
   {
	   request.setAttribute("error1", "Insufficient Funds");
	   RequestDispatcher rd=request.getRequestDispatcher("fundtransfer.jsp");
	   rd.forward(request, response);
   }
%>
  <%@include file="navbar.jsp" %>
       <div class="container">	    
               <p class="head">Transfer Money Success</p>         
             		<table class="table" >
            		  <tr>
            		    <th>From Account</th>
            		    <td><%=fromAccountNo %></td>
            		  </tr>
            		  <tr>
            		    <th>To Account</th>
            		    <td><%=toAccountNo %></td>
            		  </tr>
            		  <tr>
            		    <th>Account holder</th>
            		    <td><%= session.getAttribute("fullname")%></td>
            		  </tr>
            		  <tr>
            		    <th>Amount</th>
            		    <td class="text-danger">&#8377;<%=amount %></td>
            		  </tr>
            		  <tr>
            		    <th>Date and Time</th>
            		    <td><span><%=datetime.date() %></span><span style='margin-left:4px'><%=datetime.time() %></span></td>
            		  </tr>
            		  <tr>
            		    <th>Transaction Type</th>
            		    <td class="text-danger">Debit</td>
            		  </tr>
            		    <tr>
            		    <th><a href="home.jsp" class="home">Back Home</a></th>
            		    <td><a href="downloadreceipt.jsp" class="download">Download Receipt</a></td>
            		  </tr>
            		  
            		</table>
            			
            </div>
   <%@ include file="footer2.jsp" %>
    <%@ include file="footer1.jsp" %>
   </body>
</html>
   
   