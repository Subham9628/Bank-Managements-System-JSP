<%
  if(session.getAttribute("fullname")==null)
  {
	  response.sendRedirect("login.jsp");
  }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Bank Management Dashboard</title>
  <style>
  .space
  { 
     background-color:white;
     margin:30px 0px 100px 500px;
     text-align:center;
     height:auto;
     width:500px;
     border:10px solid green;
     border-radius:20px;
     padding-bottom: 20px;
  }
  .head
  {
    margin:0px;
    padding:5px ;
    background-color: lightgreen;
    margin-bottom: 10px;
  }
  .space label
  { 
     font-size:30px;
     
  }
  .space input
  {
     font-size:30px;
     border-radius:20px;
     text-align:center;
     margin-bottom: 20px;
     
     
  }
  #transfer
  {
     background-color: blue;
     padding:10px 20px;
     border-radius:20px;
     font-size:20px;
     text-decoration: none;
  }
  #transfer:hover
  {
        background-color: navy;
  }
  #back
  {
    margin-right:70px;
    background-color: gray;
    padding:10px 20px;
    border-radius:20px;
    font-size:20px;
    text-decoration: none;
  }
  
  </style>
</head>
<body>
      <%@ include file="navbar.jsp" %>	
      <form action="transfersuccess.jsp" method="post">
     <div class="space">
        <div class="head"><h1 style="color:blue;">Transfer Money</h1></div>
        <label>Enter Account Number</label>  
        <input  type="number" placeholder="Account Number" name="accountno" required><br>
         <%
           String error=(String)request.getAttribute("error");
           String error1=(String)request.getAttribute("error1");
        %>
        <p class=accountnoexist><%=(error!=null)?error:"" %></p>
        <label>Enter Money</label>  
        <input  type="number" placeholder="Enter Money" name="money" required><br>
         <p class=insufficientfunds><%=(error1!=null)?error1:""%></p>
        <a href="home.jsp" id="back">Back Home </a>
        <button type="submit" value="send" id="transfer">Transfer </button>
    </div>
    </form>
   <footer>
    <%@ include file="footer2.jsp"%>
   <%@ include file="footer1.jsp"%>
   </footer>
</body>
</html>