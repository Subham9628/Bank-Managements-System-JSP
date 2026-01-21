<jsp:useBean id="balanceBean" class="com.service.Balance" scope="application"/>
<html> 

<style>
  .container
  {
     margin:30px 500px 100px 500px;
     height:200px;
     width :400px;
     background-color: lightgreen;
     border-radius: 20px;
     text-align:center;
  }
  .card-title
  {
    background-color: green;
    font-size: 30px;
    margin:10px 0px;
  }
  .text-success
  {
    color:green;
    font-size: 30px;
    
   }
   button
   {
      background-color: gray;
      border-radius: 20px;
      font-size: 20px;
      padding:5px 10px;
    }
    
</style> 
<body>
		<%@ include file="navbar.jsp"%>
		   <div class="container">
					<p class="card-title">Your Account Balance</p>
					<%
					String balance=balanceBean.getBalance((String)session.getAttribute("accountno"),application);
					%>
					<p class="text-success">
						&#8377;<%=balance%>
					</p>
					<button type="button" onclick="history.back()">Back Home</button>
				</div>
	<%@ include file="footer2.jsp"%>
    <%@ include file="footer1.jsp"%>
</body>
</html>