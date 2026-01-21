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
     margin-bottom: 340px;
  }
  </style>
</head>
<body>
       
      <%@ include file="navbar.jsp" %>	
    <div class="space"></div>
   <footer>
    <%@ include file="footer2.jsp" %>
   <%@ include file="footer1.jsp" %>
   </footer>
  
</body>
</html>