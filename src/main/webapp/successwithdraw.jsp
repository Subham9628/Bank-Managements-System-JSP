<jsp:useBean id="withdraw" class="com.service.Withdraw" scope="application"/>
<jsp:useBean id="datetime" class="com.service.DateTime" scope="application"/>

<%

  int amount=Integer.parseInt(request.getParameter("withdraw"));
  String accountno=(String)session.getAttribute("accountno");
  boolean success=withdraw.withdraw(application, accountno, amount);
  if(success)
  {
%>	  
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
 .text-success
 {
   color:red;
 }
</style>

<body>
  
  <%@include file="navbar.jsp" %>
       <div class="container">
   		    
               <p class=head> Withdraw Money Success</p>
            
             		<table class="table" >
            		  <tr>
            		    <th>From Account</th>
            		    <td><%= accountno%></td>
            		  </tr>
            		  <tr>
            		    <th>To Account</th>
            		    <td>Self</td>
            		  </tr>
            		  <tr>
            		    <th>Account holder</th>
            		    <td><%= session.getAttribute("fullname")%></td>
            		  </tr>
            		  <tr>
            		    <th>Amount</th>
            		    <td class="text-success">&#8377;<%= amount%></td>
            		  </tr>
            		  <tr>
            		    <th>Date and Time</th>
            		    <td><span><%=datetime.date() %></span><span style='margin-left:4px'><%=datetime.time() %></span></td>
            		  </tr>
            		  <tr>
            		    <th>Transaction Type</th>
            		    <td class="text-success">Debit</td>
            		  </tr>
            		    <tr>
            		    <th><a href="home.jsp" class="home">Back Home</a></th>
            		    <td><a href="downloadreceipt.jsp" class="download">Download Receipt</a></td>
            		  </tr>
            		  
            		</table>
            			
            </div>
   <%@ include file="footer2.jsp" %>
    <%@ include file="footer1.jsp" %>
    <%  }
  else
  {
	    request.setAttribute("error", "Insufficient Funds");
	    RequestDispatcher rd = request.getRequestDispatcher("withdraw.jsp");
	    rd.forward(request, response);
	
  }
%>
   </body>
</html>  

